package com.example.exp20;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Set;


public class MainActivity extends AppCompatActivity {


    private static final int REQUEST_ENABLE_BT = 1;
    private BluetoothAdapter bluetoothAdapter;
    private WifiManager wifiManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
        Button btnBtOn = findViewById(R.id.btn_bt_on);
        Button btnBtOff = findViewById(R.id.btn_bt_off);
        Button btnGetPaired = findViewById(R.id.btn_get_paired);
        Button btnWifiOn = findViewById(R.id.btn_wifi_on);
        Button btnWifiOff = findViewById(R.id.btn_wifi_off);
        Button btnCheckWifi = findViewById(R.id.btn_check_wifi);
        btnBtOn.setOnClickListener(v -> turnBluetoothOn());
        btnBtOff.setOnClickListener(v -> turnBluetoothOff());
        btnGetPaired.setOnClickListener(v -> getPairedBluetoothDevices());
        btnWifiOn.setOnClickListener(v -> setWifiEnabled(true));
        btnWifiOff.setOnClickListener(v -> setWifiEnabled(false));
        btnCheckWifi.setOnClickListener(v -> checkWifiStatus());
    }


    private void turnBluetoothOn() {
        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Bluetooth not supported on this device", Toast.LENGTH_SHORT).show();
            return;
        }


        if (!bluetoothAdapter.isEnabled()) {
            Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.BLUETOOTH_CONNECT}, 2);
                    return;
                }
            }
            startActivityForResult(enableBtIntent, REQUEST_ENABLE_BT);
        } else {
            Toast.makeText(this, "Bluetooth is already ON", Toast.LENGTH_SHORT).show();
        }
    }


    private void turnBluetoothOff() {
        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Bluetooth not supported", Toast.LENGTH_SHORT).show();
            return;
        }
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.BLUETOOTH_CONNECT}, 2);
                return;
            }
        }


        if (bluetoothAdapter.isEnabled()) {
            bluetoothAdapter.disable();
            Toast.makeText(this, "Bluetooth Turned OFF", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Bluetooth is already OFF", Toast.LENGTH_SHORT).show();
        }
    }


    private void getPairedBluetoothDevices() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.BLUETOOTH_CONNECT}, 2);
                return;
            }
        }


        Set<BluetoothDevice> pairedDevices = bluetoothAdapter.getBondedDevices();
        if (pairedDevices != null && pairedDevices.size() > 0) {
            for (BluetoothDevice device : pairedDevices) {
                String deviceName = device.getName();
                String deviceHardwareAddress = device.getAddress();
                Log.d("BT_DEVICE", "Name: " + deviceName + ", MAC: " + deviceHardwareAddress);
            }


            Toast.makeText(this, "Paired devices logged in Logcat", Toast.LENGTH_SHORT).show();
        } else {
            Log.d("BT_DEVICE", "No paired devices found");
            Toast.makeText(this, "No paired devices found", Toast.LENGTH_SHORT).show();
        }
    }


    private void setWifiEnabled(boolean enabled) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            wifiManager.setWifiEnabled(enabled);
            Toast.makeText(this, "Wi-Fi " + (enabled ? "Enabled" : "Disabled"), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "On Android 10+, use Settings Panel to toggle Wi-Fi", Toast.LENGTH_SHORT).show();
            Intent panelIntent = new Intent(Settings.Panel.ACTION_INTERNET_CONNECTIVITY);
            startActivityForResult(panelIntent, 0);
        }


    }
    private void checkWifiStatus() {


        int wifiState = wifiManager.getWifiState();
        String status;
        switch (wifiState) {
            case WifiManager.WIFI_STATE_ENABLED:
                status = "Enabled";
                break;
            case WifiManager.WIFI_STATE_DISABLED:
                status = "Disabled";
                break;
            case WifiManager.WIFI_STATE_ENABLING:
                status = "Enabling";
                break;
            case WifiManager.WIFI_STATE_DISABLING:
                status = "Disabling";
                break;
            default:
                status = "Unknown";
                break;
        }


        Toast.makeText(this, "Wi-Fi Status: " + status, Toast.LENGTH_SHORT).show();
    }
}
