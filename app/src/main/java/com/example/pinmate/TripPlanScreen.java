package com.example.pinmate;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;

import java.util.ArrayList;

import adapters.RegionAdapter;
import com.example.pinmate.databinding.ActivityTripPlanScreenBinding;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import models.RegionItem;

public class TripPlanScreen extends BaseActivity {

    private ActivityTripPlanScreenBinding binding;
    private ArrayList<RegionItem> regions;
    private RegionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityTripPlanScreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        regions = new ArrayList<>();
        adapter = new RegionAdapter(this, regions);
        binding.lvRegions.setAdapter(adapter);

        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference regionsRef = database.getReference("regions");

        regionsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                regions.clear();
                for (DataSnapshot child : snapshot.getChildren()) {
                    RegionItem region = child.getValue(RegionItem.class);
                    if (region != null) {
                        regions.add(region);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(TripPlanScreen.this, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}