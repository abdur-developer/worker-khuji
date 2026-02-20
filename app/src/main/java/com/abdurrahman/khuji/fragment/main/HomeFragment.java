package com.abdurrahman.khuji.fragment.main;

import android.os.Bundle;

import android.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.Toast;

import androidx.viewpager2.widget.ViewPager2;

import com.abdurrahman.khuji.R;
import com.abdurrahman.khuji.slider.SliderAdapter;
import com.abdurrahman.khuji.slider.SliderItem;

import java.util.ArrayList;
import java.util.List;


public class HomeFragment extends Fragment {
    GridView grid_popular;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        init(view);

        slder(view);
        return view;
    }

    private void init(View v) {
        grid_popular = v.findViewById(R.id.grid_popular);
    }

    private void slder(View v) {
        ViewPager2 viewPager2 =v.findViewById(R.id.smartSlider);

        List<SliderItem> sliderItems = new ArrayList<>();
        sliderItems.add(new SliderItem(R.drawable.flag, "image 1"));
        sliderItems.add(new SliderItem(R.drawable.welcome, "Image 2"));
        sliderItems.add(new SliderItem(R.drawable.flag, "Image 3"));
        sliderItems.add(new SliderItem("https://atikulislam.xyz/images/hero.jpg", "Image from url"));

        viewPager2.setAdapter(new SliderAdapter(sliderItems, viewPager2, 5000));

        new SliderAdapter((position, title, view) -> {
            Toast.makeText(getContext(), "Position: " + position + " Title: " + title, Toast.LENGTH_SHORT).show();
        });
    }
}