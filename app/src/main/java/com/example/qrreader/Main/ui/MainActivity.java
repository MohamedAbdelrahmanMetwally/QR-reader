package com.example.qrreader.Main.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.qrreader.Main.util.FactoryViewModel;
import com.example.qrreader.Main.view_model.MainViewModel;
import com.example.qrreader.databinding.ActivityMainBinding;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class MainActivity extends AppCompatActivity {
    private FactoryViewModel factoryViewModel;
    private ActivityMainBinding binding;
    private MainViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        factoryViewModel = new FactoryViewModel();
        viewModel = factoryViewModel.create(MainViewModel.class);
        viewModel.getIsUrl().observe(this, isUrl -> {
            binding.btnGo.setVisibility(isUrl ? View.VISIBLE : View.GONE);
        });
        viewModel.getQrResult().observe(this, result -> {
            binding.tvResult.setText("The result is:");
            binding.tvPerview.setText(result);
        });
        binding.btnScan.setOnClickListener(v -> {
            IntentIntegrator integrator = new IntentIntegrator(MainActivity.this);
            integrator.setPrompt("put the camera on the QR code");
            integrator.setOrientationLocked(true);
            integrator.setBeepEnabled(true);
            integrator.initiateScan();
        });
        binding.btnGo.setVisibility(View.GONE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (result != null) {
            String qrResult = result.getContents();

            if (qrResult != null) {
                viewModel.setQrResult(qrResult);
                viewModel.setIsUrl(qrResult.startsWith("http://") || qrResult.startsWith("https://"));
            } else {
                Toast.makeText(this, "We did not find any QR code", Toast.LENGTH_SHORT).show();
                binding.tvResult.setText("No result found");
                binding.tvPerview.setText("");
                binding.btnGo.setVisibility(View.GONE);
            }
        }
    }
}
