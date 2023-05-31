package com.westendcalling.fragments

import android.graphics.Bitmap
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.accountable.utils.Constants
import com.chirp.utils.extentions.show
import com.westendcalling.R
import com.westendcalling.databinding.FragmentWebViewBinding


class WebViewFragment : Fragment() {
private lateinit var binding : FragmentWebViewBinding
private val  navArgs : WebViewFragmentArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWebViewBinding.inflate(inflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListener()
        setupWebView()
    }

    private fun setupClickListener() {
        binding.ivBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }


    private fun setupWebView() {
        binding.webView.settings.javaScriptEnabled = true
        binding.webView.settings.loadWithOverviewMode = true
        binding.webView.settings.loadWithOverviewMode = true
        binding.webView.settings.useWideViewPort = true
        binding.webView.loadUrl(navArgs.url)
        binding.webView.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                super.onPageStarted(view, url, favicon)

                if (view?.getTitle().equals("")){
                    view?.reload()
                }
                binding.progressBar.show(true)
                binding.webView.visibility = View.GONE
                view?.loadUrl("javascript:(function() {document.querySelector('[class=\\\"ndfHFb-c4YZDc-Wrql6b\\\"]').remove();})()")

            }
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                view?.loadUrl("javascript:(function() {document.querySelector('[class=\\\"ndfHFb-c4YZDc-Wrql6b\\\"]').remove();})()")
                if (view?.getTitle().equals("")){
                    binding.webView.loadUrl(navArgs.url)
                }
                val handler = Handler(Looper.getMainLooper())
                handler.postDelayed({
                    binding.progressBar.show(false)
                    binding.webView.visibility = View.VISIBLE
                },1500)
            }
        }


    }


}