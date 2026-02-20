package com.abdurrahman.khuji.activity;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;

import com.abdurrahman.khuji.R;
import com.abdurrahman.khuji.fragment.main.HomeFragment;
import com.abdurrahman.khuji.fragment.main.MenuFragment;
import com.abdurrahman.khuji.fragment.main.OneFragment;
import com.abdurrahman.khuji.fragment.main.TwoFragment;
import com.etebarian.meowbottomnavigation.MeowBottomNavigation;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class MainActivity extends AppCompatActivity {
    private int mStackLevel = 1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //hideSystemUI();
        setContentView(R.layout.activity_main);
        init();
        bottomNavigationMenu();
    }

    private void init() {
    }

    private void bottomNavigationMenu() {
        MeowBottomNavigation bottomNavigation = findViewById(R.id.bottomNavigation);
        loadFragment(new HomeFragment(), 1);

        bottomNavigation.add(new MeowBottomNavigation.Model(1, R.drawable.ic_home));
        bottomNavigation.add(new MeowBottomNavigation.Model(2, R.drawable.ic_order));
        bottomNavigation.add(new MeowBottomNavigation.Model(3, R.drawable.ic_support));
        bottomNavigation.add(new MeowBottomNavigation.Model(4, R.drawable.ic_menu));
        bottomNavigation.show(1, true);

        bottomNavigation.setOnClickMenuListener(model -> {
            int id = model.getId();
            switch (id) {

                case 1:
                    loadFragment(new HomeFragment(), 1);
                    break;
                case 2:
                    loadFragment(new OneFragment(), 2);
                    break;
                case 3:
                    loadFragment(new TwoFragment(), 3);
                    break;
                case 4:
                    loadFragment(new MenuFragment(), 4);
                    break;
            }
            return null;
        });
    }

    @SuppressLint("ResourceType")
    private void loadFragment(Fragment fragment, int level) {
        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        if (mStackLevel < level)
            ft.setCustomAnimations(R.anim.slide_left_enter, R.anim.slide_left_exit, R.anim.slide_right_enter, R.anim.slide_right_exit);
        else
            ft.setCustomAnimations(R.anim.slide_right_enter, R.anim.slide_right_exit, R.anim.slide_left_enter, R.anim.slide_left_exit);
        ft.replace(R.id.frame_layout, fragment);
        ft.commit();
        mStackLevel = level;
    }


}