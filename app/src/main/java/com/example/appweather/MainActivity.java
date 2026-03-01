package com.example.appweather;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private RadioGroup radioGroupCity;
    private RadioGroup radioGroupPeriod;
    private final CityInfo[] cities = {
            new CityInfo("moscow", 4368),
            new CityInfo("sankt-peterburg", 4079),
            new CityInfo("novosibirsk", 4690),
            new CityInfo("yekaterinburg", 4517),
            new CityInfo("kazan", 4364),
            new CityInfo("vladivostok", 4877)
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        radioGroupCity = findViewById(R.id.radioGroupCity);
        radioGroupPeriod = findViewById(R.id.radioGroupPeriod);
        Button buttonLaunch = findViewById(R.id.buttonLaunch);
        buttonLaunch.setOnClickListener(v -> {
            int selectedCityId = radioGroupCity.getCheckedRadioButtonId();
            if (selectedCityId == -1) {
                Toast.makeText(MainActivity.this, "Выберите город", Toast.LENGTH_SHORT).show();
                return;
            }
            int cityIndex = -1;
            if (selectedCityId == R.id.radioMoscow) cityIndex = 0;
            else if (selectedCityId == R.id.radioSpb) cityIndex = 1;
            else if (selectedCityId == R.id.radioNovosibirsk) cityIndex = 2;
            else if (selectedCityId == R.id.radioEkaterinburg) cityIndex = 3;
            else if (selectedCityId == R.id.radioKazan) cityIndex = 4;
            else if (selectedCityId == R.id.radioVladivostok) cityIndex = 5;
            String url = getUrl(cityIndex);
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            try {
                startActivity(browserIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(MainActivity.this, "Не найден браузер для открытия ссылки", Toast.LENGTH_LONG).show();
            }
        });
    }

    @NonNull
    private String getUrl(int cityIndex) {
        CityInfo selectedCity = cities[cityIndex];
        int selectedPeriodId = radioGroupPeriod.getCheckedRadioButtonId();
        String periodPath = "";
        if (selectedPeriodId == R.id.radioToday) {
            periodPath = "";
        } else if (selectedPeriodId == R.id.radioTomorrow) {
            periodPath = "tomorrow";
        } else if (selectedPeriodId == R.id.radio3Days) {
            periodPath = "3-days";
        } else if (selectedPeriodId == R.id.radio10Days) {
            periodPath = "10-days";
        }
        String baseUrl = "https://www.gismeteo.ru/weather-" + selectedCity.slug + "-" + selectedCity.code + "/";
        return baseUrl + (periodPath.isEmpty() ? "" : periodPath + "/");
    }

    private static class CityInfo {
        String slug;
        int code;

        CityInfo(String slug, int code) {
            this.slug = slug;
            this.code = code;
        }
    }
}
