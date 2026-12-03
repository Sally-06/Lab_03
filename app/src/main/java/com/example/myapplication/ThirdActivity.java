package com.example.myapplication;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThirdActivity extends AppCompatActivity {

    private Button btnStartGPS, btnStopGPS;
    private TextView txtWidth, txtLenght;
    public LocationManager locMan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_third);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnStartGPS = findViewById(R.id.btnStartGPS);
        btnStopGPS = findViewById(R.id.btnStopGPS);
        txtWidth = findViewById(R.id.txtWidth);
        txtLenght = findViewById(R.id.txtLength);

        btnStartGPS.setEnabled(true);
        btnStopGPS.setEnabled(false);

        locMan = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        LocationListener lokalizacjaListener = new LocationListener() {
            @Override
            public void onLocationChanged(Location currentPos) {
                String currentWidth = Double.toString(currentPos.getLatitude());
                String currentLenght = Double.toString(currentPos.getLongitude());

                txtWidth.setText(currentWidth);
                txtLenght.setText(currentLenght);
            }

            @Override
            public void onStatusChanged(String provider, int status, Bundle extras) {
            }

            @Override
            public void onProviderEnabled(String provider) {
            }

            @Override
            public void onProviderDisabled(String provider) {
            }
        };

        btnStartGPS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View widok) {
                btnStartGPS.setEnabled(false);
                btnStopGPS.setEnabled(true);

                if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                        && checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, 99);
                    return;
                }
                locMan.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0, lokalizacjaListener);
            }
        });

        btnStopGPS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View widok) {
                btnStartGPS.setEnabled(true);
                btnStopGPS.setEnabled(false);
                locMan.removeUpdates(lokalizacjaListener);
            }
        });
    }
}