package com.example.casper.jnuexperiment2025.fragment;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.casper.jnuexperiment2025.R;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdate;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdateFactory;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TextureMapView;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;

public class TencentMapFragment extends Fragment {

    private TextureMapView mapView;
    private TencentMap tencentMap;

    private Bitmap resizeBitmap(int resourceId, int width, int height) {
        // 1. 将Drawable资源加载为Bitmap
        Bitmap originalBitmap = BitmapFactory.decodeResource(getResources(), resourceId);
        if (originalBitmap == null) {
            return null;
        }
        // 2. 缩放Bitmap到指定大小
        Bitmap scaledBitmap = Bitmap.createScaledBitmap(originalBitmap, width, height, false);
        // 3. 回收原始Bitmap以释放内存（重要）
        originalBitmap.recycle();
        return scaledBitmap;
    }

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
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_tencent_map, container, false);
        mapView = rootView.findViewById(R.id.map_view_content);
        tencentMap = mapView.getMap();
        tencentMap.getUiSettings().setZoomControlsEnabled(true);

        LatLng centerPoint = new LatLng(22.249942,113.534341);
        CameraUpdate cameraSigma =
                CameraUpdateFactory.newCameraPosition(new CameraPosition(
                        centerPoint,
                        16,  //目标缩放级别
                        0f, //目标倾斜角[0.0 ~ 45.0] (垂直地图时为0)
                        0f)); //目标旋转角 0~360° (正北方为0)
        tencentMap.moveCamera(cameraSigma); //移动地图

        MarkerOptions markerOptions = new MarkerOptions(centerPoint)
                .title("暨南大学珠海校区")
                .snippet("地址：珠海市香洲区前山路206号")
                .icon(BitmapDescriptorFactory.fromResource(R.drawable.jnu_logo));

        // 使用上面定义的方法将图标缩放到48x48像素（可根据需要调整）
        Bitmap smallIcon = resizeBitmap(R.drawable.jnu_logo, 96, 96);
        if (smallIcon != null) {
            markerOptions.icon(BitmapDescriptorFactory.fromBitmap(smallIcon));
        } else {
            // 如果缩放失败，使用默认图标作为备选
            markerOptions.icon(BitmapDescriptorFactory.defaultMarker());
        }

        Marker marker = tencentMap.addMarker(markerOptions);

        tencentMap.setOnMarkerClickListener(new TencentMap.OnMarkerClickListener(){
            @Override
            public boolean onMarkerClick(Marker marker) {
                Toast.makeText(getActivity(), marker.getTitle(), Toast.LENGTH_SHORT).show();
                return true;
            }
        });
//设置Marker支持点击
        marker.setClickable(true);

        return rootView;
    }
}