package com.abdurrahman.khuji.fragment.first;

import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.abdurrahman.khuji.R;

public class LoginFragment extends Fragment {
    TextView tv_send_otp;
    EditText phn_number;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
       View view = inflater.inflate(R.layout.fragment_login, container, false);
       init(view);
       onClick();

       return view;
    }

    private void onClick() {
        tv_send_otp.setOnClickListener(v->{
            String number = phn_number.getText().toString();
            if (number.length() != 11){
                Toast.makeText(getContext(), "Enter valid number", Toast.LENGTH_SHORT).show();
                return;
            }
            loadFragment(new OTPFragment());
        });
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        fragmentTransaction.replace(R.id.authFragment, fragment);
        fragmentTransaction.commit();
    }

    private void init(View v) {
        tv_send_otp = v.findViewById(R.id.tv_send_otp);
        phn_number = v.findViewById(R.id.phn_number);
    }
}