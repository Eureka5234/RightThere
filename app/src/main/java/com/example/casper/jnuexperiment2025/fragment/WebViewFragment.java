package com.example.casper.jnuexperiment2025.fragment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.casper.jnuexperiment2025.R;

public class WebViewFragment extends Fragment {

    private WebView webView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_webview, container, false);
        webView = view.findViewById(R.id.web_view);

        // 配置WebView
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);  // 启用JavaScript
        webSettings.setDomStorageEnabled(true);  // 启用DOM存储
        webSettings.setCacheMode(WebSettings.LOAD_DEFAULT);  // 使用默认缓存模式
        webSettings.setLoadWithOverviewMode(true);  // 缩放至屏幕大小
        webSettings.setUseWideViewPort(true);  // 使用wide viewport

        // 设置WebViewClient - 核心修复
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                try {
                    // 1. 处理特殊协议（如电话、邮件、地图等）
                    if (url.startsWith("tel:") ||
                            url.startsWith("mailto:") ||
                            url.startsWith("sms:") ||
                            url.startsWith("geo:") ||
                            url.startsWith("market:") ||
                            url.startsWith("intent:")) {

                        // 尝试启动能处理此Intent的系统应用
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                        return true; // 表示此链接已被处理，WebView无需再加载
                    }

                    // 2. 处理第三方应用协议（如微信、支付宝等）
                    else if (url.startsWith("weixin://") ||
                            url.startsWith("alipays://") ||
                            url.startsWith("tbopen://") ||
                            url.startsWith("mqqapi://")) {

                        try {
                            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                            startActivity(intent);
                        } catch (Exception e) {
                            // 如果没有安装对应应用，提示用户
                            Toast.makeText(getActivity(), "未安装相关应用", Toast.LENGTH_SHORT).show();
                        }
                        return true;
                    }

                    // 3. 对于http和https链接，让WebView自己加载
                    else if (url.startsWith("http://") || url.startsWith("https://")) {
                        view.loadUrl(url);
                        return true; // 注意：这里返回true表示我们已经处理了这个链接
                    }

                    // 4. 其他未知协议，可以拦截并提示
                    else {
                        // 可以选择弹窗提示用户
                        // Toast.makeText(getActivity(), "无法处理的链接类型：" + url, Toast.LENGTH_SHORT).show();
                        return true; // 拦截此链接
                    }

                } catch (Exception e) {
                    // 防止因为没有处理此协议的应用而导致崩溃
                    e.printStackTrace();
                    return true; // 发生异常时也拦截此链接
                }
            }
        });

        // 修改初始加载的网址为HTTPS - 重要！
        webView.loadUrl("https://www.baidu.com"); // 从 http 改为 https

        return view;
    }

    public boolean canGoBack() {
        return webView != null && webView.canGoBack();
    }

    public void goBack() {
        if (webView != null) {
            webView.goBack();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (webView != null) {
            webView.onResume();
            webView.onResume(); // 恢复WebView状态
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (webView != null) {
            webView.onPause(); // 暂停WebView
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (webView != null) {
            webView.stopLoading(); // 停止加载
            webView.destroy(); // 销毁WebView
        }
    }
}