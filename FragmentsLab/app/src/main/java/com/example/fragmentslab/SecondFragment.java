package com.example.fragmentslab;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SecondFragment extends Fragment {

    private TextView valueDisplay;
    private SeekBar slider;
    private int currentValue = 0;

    private static final String STATE_VALUE = "state_value";

    public SecondFragment() {
        // This constructor tells the Fragment which layout to use
        super(R.layout.fragment_second);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        valueDisplay = view.findViewById(R.id.txtValue);
        slider = view.findViewById(R.id.seekControl);

        // Restore state if the fragment was recreated (e.g., screen rotation)
        if (savedInstanceState != null) {
            currentValue = savedInstanceState.getInt(STATE_VALUE, 0);
            slider.setProgress(currentValue);
            valueDisplay.setText("Valeur actuelle : " + currentValue);
        }

        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentValue = progress;
                valueDisplay.setText("Valeur actuelle : " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Not needed for this logic
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Not needed for this logic
            }
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        // Save the current value before the fragment is destroyed
        outState.putInt(STATE_VALUE, currentValue);
        super.onSaveInstanceState(outState);
    }
}