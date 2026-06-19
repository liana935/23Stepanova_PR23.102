package com.example.walletapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.walletapp.ui.DeliveryFragment;
import com.example.walletapp.ui.PaymentFragment;
import com.example.walletapp.ui.TrackingFragment;
import com.example.walletapp.ui.WalletFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);

        // По умолчанию показываем Wallet
        loadFragment(new WalletFragment());

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_wallet) {
                loadFragment(new WalletFragment());
                return true;
            } else if (id == R.id.nav_payment) {
                loadFragment(new PaymentFragment());
                return true;
            } else if (id == R.id.nav_tracking) {
                loadFragment(new TrackingFragment());
                return true;
            } else if (id == R.id.nav_delivery) {
                loadFragment(new DeliveryFragment());
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);  // ← ИСПРАВЛЕНО!
        transaction.commit();
    }
}