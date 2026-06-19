package com.example.walletapp.ui;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.walletapp.R;

public class DeliveryFragment extends Fragment {

    private ProgressBar progressBar;
    private TextView tvProgress;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_delivery, container, false);

        progressBar = view.findViewById(R.id.progressBar);
        tvProgress = view.findViewById(R.id.tvProgress);

        // Анимация прогресс-бара
        new Handler().postDelayed(() -> {
            int progress = 0;
            while (progress <= 100) {
                int finalProgress = progress;
                new Handler().post(() -> {
                    progressBar.setProgress(finalProgress);
                    tvProgress.setText(finalProgress + "%");
                });
                progress += 10;
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, 500);

        return view;
    }
}