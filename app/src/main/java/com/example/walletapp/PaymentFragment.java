package com.example.walletapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.walletapp.R;

public class PaymentFragment extends Fragment {

    private RadioGroup radioGroup;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_payment, container, false);

        radioGroup = view.findViewById(R.id.radioGroup);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioWallet) {
                Toast.makeText(getContext(), "Выбрано: Pay with wallet", Toast.LENGTH_SHORT).show();
            } else if (checkedId == R.id.radioCard) {
                Toast.makeText(getContext(), "Выбрано: Credit / Debit card", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}