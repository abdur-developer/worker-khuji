package com.abdurrahman.khuji.fragment.first;

import android.annotation.SuppressLint;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.app.Fragment;
import android.widget.TextView;
import android.widget.Toast;

import com.abdurrahman.khuji.R;
import com.abdurrahman.khuji.pin.PinView;

import java.util.Objects;

public class OTPFragment extends Fragment {
    private TextView tv_timer, tv_resend_otp, tv_verify;
    private PinView pinView;
    private Context context;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_otp, container, false);
        sendOtp("01709409266");
        init(view);
        countDown();
        onclick();
        return view;
    }

    private void sendOtp(String number) {
        //send otp
        Toast.makeText(getContext(), "OTP sent", Toast.LENGTH_SHORT).show();
    }

    @SuppressLint("SetTextI18n")
    private void countDown() {
        long duration = 1000 * 120; //120 second
        long interval = 1000; //update by 1 second
        new CountDownTimer(duration, interval) {

            @Override
            public void onTick(long millisUntilFinished) {
                long min = millisUntilFinished / 60000;
                long sec = (millisUntilFinished % 60000) / 1000;
                String second = String.valueOf(sec);
                if (sec < 10) second = "0" + second;
                tv_timer.setText("0" + min + " : " + second);
            }

            @Override
            public void onFinish() {
                tv_timer.setVisibility(View.GONE);
                tv_resend_otp.setVisibility(View.VISIBLE);
            }
        }.start();
    }

    private void onclick() {
        tv_verify.setOnClickListener(v -> {
            String pin = Objects.requireNonNull(pinView.getText()).toString();
            if (pin.length() != 6){
                Toast.makeText(getContext(), "Enter valid pin", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(context, pin, Toast.LENGTH_SHORT).show();
            loadFragment(new IsWorkerFragment());
        });
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        fragmentTransaction.replace(R.id.authFragment, fragment);
        fragmentTransaction.commit();
    }

    private void init(View v) {
        tv_resend_otp = v.findViewById(R.id.tv_resend_otp);
        tv_timer = v.findViewById(R.id.tv_timer);
        tv_verify = v.findViewById(R.id.tv_verify);
        pinView = v.findViewById(R.id.firstPinView);
        context = getContext();
    }

    private void pin() {
        pinView.setAnimationEnable(true);// start animation when adding text
    }
}