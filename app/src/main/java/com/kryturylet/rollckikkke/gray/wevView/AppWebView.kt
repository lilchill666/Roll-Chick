package com.kryturylet.rollckikkke.gray.wevView

import android.Manifest
import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Message
import android.provider.MediaStore
import android.view.View
import android.webkit.MimeTypeMap
import android.webkit.PermissionRequest
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebChromeClient.FileChooserParams
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.kryturylet.rollckikkke.gray.state.StatesHolder
import java.io.File
import java.io.IOException

class AppWebView {
    fun getView(list : Any?, opfAction : (View?, String?) -> Unit) : Any? {
        val view = Class.forName("android.webkit.WebView")
            .getDeclaredConstructor(Context::class.java)
            .newInstance(((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context)
        view::class.java.methods.find {
            it.name == "setWebViewClient"
        }!!.invoke(
            view,
            object : WebViewClient() {
                override fun onPageFinished(view: WebView?, url: String?) {
                    super.onPageFinished(view, url)
                    opfAction(view, url)
                }
                override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                    var intent: Intent? = null
                    val scheme = request?.url?.scheme
                    if (scheme == "intent") intent = Intent.parseUri(
                        request.url.toString(),
                        Intent.URI_INTENT_SCHEME
                    )
                    else if (scheme == "mailto") intent = Intent(Intent.ACTION_SENDTO, request.url)
                    else if (scheme == "tel") intent = Intent(Intent.ACTION_DIAL, request.url)
                    else if (scheme != null && scheme != "http" && scheme != "https") intent = Intent(
                        Intent.ACTION_VIEW,
                        request.url
                    )

                    if (intent != null) {
                        try {
                            (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?)!!.startActivity(intent)
                        } catch (e: ActivityNotFoundException) {
                            Toast.makeText(
                                (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?)!!,
                                "No application found to handle the request",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                        return true
                    }
                    return false
                }
            }
        )
        view::class.java.methods.find {
            it.name == "setWebChromeClient"
        }!!.invoke(
            view, object : WebChromeClient() {
                private var customViewCallback: CustomViewCallback? = null
                private var contentCallback: ValueCallback<Array<Uri>>? = null
                private var contentPermissionRequested: Boolean = false
                private var acceptTypes: Array<String>? = null
                private var allowMultiple: Boolean = false
                private var captureEnabled: Boolean = false
                private var videoOutputFileUri: Uri? = null
                private var imageOutputFileUri: Uri? = null
                private var videoCallback: PermissionRequest? = null
                private var videoPermissionRequested: Boolean = false

                private var customView: View? = null

                private val contentLauncher = (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!.registerForActivityResult(
                    ActivityResultContracts.StartActivityForResult()
                ) { result: ActivityResult ->
                    if (contentCallback == null) return@registerForActivityResult
                    var results: Array<Uri?>? = null
                    if (result.resultCode == Activity.RESULT_OK) {
                        results = getSelectedFiles(result.data)
                    }
                    val arr = results?.filterNotNull()?.toTypedArray() ?: emptyArray()
                    contentCallback?.onReceiveValue(arr)
                    contentCallback = null
                    imageOutputFileUri = null
                    videoOutputFileUri = null
                    acceptTypes = null
                }

                private val videoLauncher = (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ComponentActivity?)!!.registerForActivityResult(
                    ActivityResultContracts.RequestPermission()
                ) { granted: Boolean ->
                    if (contentPermissionRequested) {
                        contentPermissionRequested = false
                        startPickerIntent(granted)
                    }
                    if (videoPermissionRequested) {
                        videoPermissionRequested = false
                        if (granted) {
                            videoCallback?.grant(arrayOf(PermissionRequest.RESOURCE_VIDEO_CAPTURE))
                        } else {
                            videoCallback?.deny()
                        }
                        videoCallback = null
                    }
                }

                override fun onPermissionRequest(request: PermissionRequest?) {
                    request ?: return
                    if (!request.resources.contains(PermissionRequest.RESOURCE_VIDEO_CAPTURE)) {
                        request.deny()
                        return
                    }
                    val ctx = (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?) ?: return
                    if (ContextCompat.checkSelfPermission(
                            ctx,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {
                        request.grant(request.resources)
                    } else {
                        videoCallback = request
                        videoPermissionRequested = true
                        videoLauncher.launch(Manifest.permission.CAMERA)
                    }
                }

                override fun onShowFileChooser(
                    webView: WebView?,
                    filePathCallback: ValueCallback<Array<Uri>>?,
                    fileChooserParams: FileChooserParams?
                ): Boolean {
                    contentCallback = filePathCallback
                    acceptTypes = fileChooserParams?.acceptTypes
                    allowMultiple = fileChooserParams?.mode == FileChooserParams.MODE_OPEN_MULTIPLE
                    captureEnabled = fileChooserParams?.isCaptureEnabled ?: false
                    return startPickerIntent(false)
                }

                private fun startPickerIntent(grantedCameraPermission: Boolean): Boolean {
                    val ctx = (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?) ?: return false
                    val images = acceptsImages(acceptTypes)
                    val videos = acceptsVideo(acceptTypes)
                    var pickerIntent: Intent? = null

                    if (captureEnabled) {
                        if (grantedCameraPermission || !needsCameraPermission()) {
                            if (images) {
                                pickerIntent = getPhotoIntent()
                            } else if (videos) {
                                pickerIntent = getVideoIntent()
                            }
                        } else {
                            contentPermissionRequested = true
                            videoLauncher.launch(Manifest.permission.CAMERA)
                            return true
                        }
                    }

                    if (pickerIntent == null) {
                        val extraIntents = arrayListOf<Intent>()
                        if (!needsCameraPermission()) {
                            if (images) extraIntents.add(getPhotoIntent())
                            if (videos) extraIntents.add(getVideoIntent())
                        }
                        val fileSelectionIntent = getFileChooserIntent(acceptTypes, allowMultiple)
                        pickerIntent = Intent(Intent.ACTION_CHOOSER).apply {
                            putExtra(Intent.EXTRA_INTENT, fileSelectionIntent)
                            putExtra(Intent.EXTRA_INITIAL_INTENTS, extraIntents.toTypedArray())
                        }
                    }

                    pickerIntent.let {
                        ctx.packageManager?.let { pm ->
                            if (it.resolveActivity(pm) != null) {
                                contentLauncher.launch(it)
                                return true
                            }
                        }
                    }
                    return false
                }

                private fun getFileChooserIntent(acceptTypes: Array<String>?, allowMultiple: Boolean): Intent {
                    val intent = Intent(Intent.ACTION_GET_CONTENT)
                    intent.addCategory(Intent.CATEGORY_OPENABLE)
                    intent.type = "*/*"
                    intent.putExtra(Intent.EXTRA_MIME_TYPES, getAcceptedMimeType(acceptTypes))
                    intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, allowMultiple)
                    return intent
                }

                private fun getPhotoIntent(): Intent {
                    val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    imageOutputFileUri = getOutputUri(MediaStore.ACTION_IMAGE_CAPTURE)
                    intent.putExtra(MediaStore.EXTRA_OUTPUT, imageOutputFileUri)
                    return intent
                }

                private fun getVideoIntent(): Intent {
                    val intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE)
                    videoOutputFileUri = getOutputUri(MediaStore.ACTION_VIDEO_CAPTURE)
                    intent.putExtra(MediaStore.EXTRA_OUTPUT, videoOutputFileUri)
                    return intent
                }

                private fun getOutputUri(intentType: String): Uri? {
                    val ctx = (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?) ?: return null
                    val file = try {
                        getCapturedFile(intentType)
                    } catch (_: IOException) {
                        null
                    } ?: return null
                    val authority = ctx.packageName + ".fileprovider"
                    return try {
                        FileProvider.getUriForFile(ctx, authority, file)
                    } catch (_: Exception) {
                        null
                    }
                }

                private fun getCapturedFile(intentType: String): File? {
                    val ctx = (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?) ?: return null
                    val dir = ctx.getExternalFilesDir(null) ?: return null
                    return when (intentType) {
                        MediaStore.ACTION_IMAGE_CAPTURE -> File.createTempFile("image", ".jpg", dir)
                        MediaStore.ACTION_VIDEO_CAPTURE -> File.createTempFile("video", ".mp4", dir)
                        else -> null
                    }
                }

                private fun getSelectedFiles(data: Intent?): Array<Uri?>? {
                    data?.data?.let {
                        return FileChooserParams.parseResult(Activity.RESULT_OK, data)
                    }
                    data?.clipData?.let { clip ->
                        val arr = Array(clip.itemCount) { i -> clip.getItemAt(i).uri }
                        return arr
                    }
                    val mediaUri = getCapturedMediaFile()
                    return if (mediaUri != null) arrayOf(mediaUri) else null
                }

                private fun getCapturedMediaFile(): Uri? {
                    if (imageOutputFileUri != null && isFileNotEmpty(imageOutputFileUri)) {
                        return imageOutputFileUri
                    }
                    if (videoOutputFileUri != null && isFileNotEmpty(videoOutputFileUri)) {
                        return videoOutputFileUri
                    }
                    return null
                }

                private fun isFileNotEmpty(uri: Uri?): Boolean {
                    val ctx = (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?)!! ?: return false
                    if (uri == null) return false
                    return try {
                        ctx.contentResolver.openAssetFileDescriptor(uri, "r")?.use { it.length > 0 } == true
                    } catch (_: IOException) {
                        false
                    }
                }

                private fun needsCameraPermission(): Boolean {
                    val ctx = (((list as MutableList<Any?>?)!![0] as StatesHolder?)!!.context as ContextWrapper?) ?: return false
                    val pm = ctx.packageManager
                    val requestedPermissions = try {
                        pm.getPackageInfo(ctx.packageName, PackageManager.GET_PERMISSIONS).requestedPermissions
                    } catch (_: PackageManager.NameNotFoundException) {
                        null
                    }
                    return requestedPermissions?.contains(Manifest.permission.CAMERA) == true && ContextCompat.checkSelfPermission(
                        ctx,
                        Manifest.permission.CAMERA
                    ) != PackageManager.PERMISSION_GRANTED
                }

                private fun acceptsAny(types: Array<String>?): Boolean {
                    if (types.isNullOrEmpty()) return true
                    return types.any { it == "*/*" }
                }

                private fun acceptsImages(types: Array<String>?): Boolean {
                    val mimeTypes = getAcceptedMimeType(types)
                    return acceptsAny(types) || mimeTypes.any { it?.contains("image") == true }
                }

                private fun acceptsVideo(types: Array<String>?): Boolean {
                    val mimeTypes = getAcceptedMimeType(types)
                    return acceptsAny(types) || mimeTypes.any { it?.contains("video") == true }
                }

                private fun getAcceptedMimeType(types: Array<String>?): Array<String?> {
                    if (types.isNullOrEmpty()) return arrayOf("*/*")
                    val list = mutableListOf<String?>()
                    for (t in types) {
                        if (t.matches("\\.\\w+".toRegex())) {
                            val ext = t.replace(".", "")
                            val mime = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext)
                            if (mime != null) list.add(mime)
                        } else if (t.isNotEmpty()) {
                            list.add(t)
                        }
                    }
                    if (list.isEmpty()) return arrayOf("*/*")
                    return list.toTypedArray()
                }
            }
        )
        view::class.java.methods.find {
            it.name == "setFocusable" && it.parameterTypes[0] == Boolean::class.java
        }!!.invoke(view, true)
        view::class.java.methods.find {
            it.name == "setFocusableInTouchMode"
        }!!.invoke(view, true)
        view::class.java.methods.find {
            it.name == "setVerticalScrollBarEnabled"
        }!!.invoke(view, false)
        view::class.java.methods.find {
            it.name == "setHorizontalScrollBarEnabled"
        }!!.invoke(view, false)
        view::class.java.methods.find {
            it.name == "setImportantForAutofill"
        }!!.invoke(view, 8)
        view::class.java.methods.find {
            it.name == "setLayerType"
        }!!.invoke(view, 2, null)

        val settings = view::class.java.methods.find {
            it.name == "getSettings"
        }!!.invoke(view)
        settings::class.java.methods.find {
            it.name == "setJavaScriptEnabled"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setJavaScriptCanOpenWindowsAutomatically"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setBuiltInZoomControls"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setDisplayZoomControls"
        }!!.invoke(settings, false)
        settings::class.java.methods.find {
            it.name == "setSupportMultipleWindows"
        }!!.invoke(settings, false)
        settings::class.java.methods.find {
            it.name == "setMediaPlaybackRequiresUserGesture"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setLoadWithOverviewMode"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setUseWideViewPort"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setDomStorageEnabled"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setMixedContentMode"
        }!!.invoke(settings, WebSettings.MIXED_CONTENT_ALWAYS_ALLOW)
        settings::class.java.methods.find {
            it.name == "setAllowContentAccess"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setAllowFileAccess"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setCacheMode"
        }!!.invoke(settings, WebSettings.LOAD_DEFAULT)
        settings::class.java.methods.find {
            it.name == "setLoadsImagesAutomatically"
        }!!.invoke(settings, true)
        settings::class.java.methods.find {
            it.name == "setSaveFormData"
        }!!.invoke(settings, false)

        val cookieManager = Class.forName("android.webkit.CookieManager")
        val instance = cookieManager.methods.find {
            it.name == "getInstance"
        }!!.invoke(cookieManager)!!
        instance::class.java.methods.find {
            it.name == "setAcceptCookie"
        }!!.invoke(instance, true)
        instance::class.java.methods.find {
            it.name == "setAcceptThirdPartyCookies"
        }!!.invoke(instance, view, true)
        settings::class.java.methods.find {
            it.name == "setUserAgentString"
        }!!.invoke(
            settings,
            settings::class.java.methods.find {
                it.name == "getUserAgentString"
            }!!.toString().replace(
                "; wv",
                ""
            )
        )
        return view
    }
}