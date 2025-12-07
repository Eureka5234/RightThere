package com.example.casper.jnuexperiment2025.fragment;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.casper.jnuexperiment2025.R;
import com.example.casper.jnuexperiment2025.dataop.DataDownloader;
import com.example.casper.jnuexperiment2025.dataop.Shop;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdate;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdateFactory;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TextureMapView;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;

import java.util.List;

public class TencentMapFragment extends Fragment {

    private TextureMapView mapView;
    private TencentMap tencentMap;

    public TencentMapFragment() {
        // Required empty public constructor
    }

    public static TencentMapFragment newInstance() {
        return new TencentMapFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_tencent_map, container, false);
        mapView = rootView.findViewById(R.id.map_view_content);
        tencentMap = mapView.getMap();
        tencentMap.getUiSettings().setZoomControlsEnabled(true);

        // 设置默认中心点
        LatLng centerPoint = new LatLng(22.249942, 113.534341);
        CameraUpdate cameraSigma = CameraUpdateFactory.newCameraPosition(new CameraPosition(
                centerPoint,
                14,  // 稍微缩小一点，以便看到更多商店
                0f,
                0f));
        tencentMap.moveCamera(cameraSigma);

        // 添加默认的暨南大学标记
        addJnuMarker(centerPoint);

        // 使用AsyncTask下载并显示商店数据
        new DownloadShopTask().execute();

        return rootView;
    }

    private void addJnuMarker(LatLng position) {
        // 缩放图标
        Bitmap smallIcon = resizeBitmap(R.drawable.jnu_logo, 96, 96);
        MarkerOptions markerOptions = new MarkerOptions(position)
                .title("暨南大学珠海校区")
                .snippet("地址：珠海市香洲区前山路206号");

        if (smallIcon != null) {
            markerOptions.icon(BitmapDescriptorFactory.fromBitmap(smallIcon));
        } else {
            markerOptions.icon(BitmapDescriptorFactory.defaultMarker());
        }

        Marker marker = tencentMap.addMarker(markerOptions);
        marker.setClickable(true);

        // 设置标记点击监听器
        tencentMap.setOnMarkerClickListener(new TencentMap.OnMarkerClickListener() {
            @Override
            public boolean onMarkerClick(Marker marker) {
                Toast.makeText(requireActivity(), marker.getTitle(), Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }

    private void addShopMarkers(List<Shop> shops) {
        if (shops == null || shops.isEmpty()) {
            Toast.makeText(requireActivity(), "没有找到商店数据", Toast.LENGTH_SHORT).show();
            return;
        }

        // 为每个商店添加标记
        for (Shop shop : shops) {
            LatLng shopLocation = new LatLng(shop.getLatitude(), shop.getLongitude());

            MarkerOptions markerOptions = new MarkerOptions(shopLocation)
                    .title(shop.getName())
                    .snippet(shop.getMemo())
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));

            tencentMap.addMarker(markerOptions);
        }

        Toast.makeText(requireActivity(), "已加载 " + shops.size() + " 个商店位置", Toast.LENGTH_SHORT).show();
    }

    private Bitmap resizeBitmap(int resourceId, int width, int height) {
        Bitmap originalBitmap = BitmapFactory.decodeResource(getResources(), resourceId);
        if (originalBitmap == null) {
            return null;
        }
        Bitmap scaledBitmap = Bitmap.createScaledBitmap(originalBitmap, width, height, false);
        originalBitmap.recycle();
        return scaledBitmap;
    }

    // AsyncTask用于后台下载数据
    private class DownloadShopTask extends AsyncTask<Void, Void, List<Shop>> {

        @Override
        protected List<Shop> doInBackground(Void... voids) {
            // 在后台线程中下载和解析数据
            return DataDownloader.parseShopListWithJSONObject();
        }

        @Override
        protected void onPostExecute(List<Shop> shops) {
            // 回到UI线程，在地图上添加标记
            addShopMarkers(shops);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mapView != null) {
            mapView.onDestroy();
        }
    }
}