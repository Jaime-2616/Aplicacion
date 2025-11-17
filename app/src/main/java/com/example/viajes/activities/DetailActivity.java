package com.example.viajes.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.example.viajes.R;
import com.example.viajes.adapters.PicListAdapter;
import com.example.viajes.databinding.ActivityDetailBinding;
import com.example.viajes.domain.ItemModel;

import java.util.ArrayList;

public class DetailActivity extends AppCompatActivity {
private ActivityDetailBinding binding;
private ItemModel object;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding= ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        object= (ItemModel) getIntent().getSerializableExtra("object");
        initList();
        setVariable();
    }

    private void setVariable() {
        binding.titleTxt.setText(object.getTitle());
        binding.priceTxt.setText("$"+object.getPrice());
        binding.backBtn.setOnClickListener(v->finish());
        binding.bedTxt.setText(object.getBed()+"Ohea");
        binding.descriptionTxt.setText(object.getDescription());
        binding.addressTxt.setText(object.getAddress());
        binding.ratingTxt.setText(object.getScore()+"rating");
        binding.ratingBar.setRating((float)object.getScore());

        if(object.isGuide()){
            binding.guideTxt.setText("Guide");
        }else{
            binding.guideTxt.setText("NO-Guide");
        }
        if(object.isWifi()){
            binding.wifiTxt.setText(("Wifi"));
        }else {
            binding.wifiTxt.setText(("No-Wifi"));
        }
    }

    private void  initList(){
        ArrayList<String> picList=new ArrayList<>(object.getPic());
        Glide.with(this)
                .load(picList.get(0))
                .into(binding.pic);

        binding.picList.setAdapter(new PicListAdapter(binding.pic, picList));
        binding.picList.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false));
    }
}