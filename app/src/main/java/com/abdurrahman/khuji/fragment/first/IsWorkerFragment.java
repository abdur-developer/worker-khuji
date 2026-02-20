package com.abdurrahman.khuji.fragment.first;

import android.content.Intent;
import android.os.Bundle;

import android.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.cardview.widget.CardView;

import com.abdurrahman.khuji.R;
import com.abdurrahman.khuji.activity.MainActivity;

public class IsWorkerFragment extends Fragment {
    CardView card_worker, card_seller;
    final int SELLER = 1, WORKER = 2;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_is_worker, container, false);
        init(view);
        onClick();
        return view;
    }

    private void onClick() {
        card_seller.setOnClickListener(v-> goMain(SELLER));
        card_seller.setOnClickListener(v-> goMain(WORKER));
    }

    private void goMain(int i) {

        startActivity(new Intent(getContext(), MainActivity.class));
    }

    private void init(View v) {
        card_worker = v.findViewById(R.id.card_worker);
        card_seller = v.findViewById(R.id.card_seller);
    }
}