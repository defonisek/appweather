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

    // Данные городов: слаг и код для Gismeteo
    private final CityInfo[] cities = {
            new CityInfo("Москва", "moscow", 4368),
            new CityInfo("Санкт-Петербург", "sankt-peterburg", 4079),
            new CityInfo("Новосибирск", "novosibirsk", 4690),
            new CityInfo("Екатеринбург", "yekaterinburg", 4517),
            new CityInfo("Казань", "kazan", 4364),
            new CityInfo("Владивосток", "vladivostok", 4877)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroupCity = findViewById(R.id.radioGroupCity);
        radioGroupPeriod = findViewById(R.id.radioGroupPeriod);
        Button buttonLaunch = findViewById(R.id.buttonLaunch);

        buttonLaunch.setOnClickListener(v -> {
            // Получаем выбранный город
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

            // Открываем браузер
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

        // Получаем выбранный период
        int selectedPeriodId = radioGroupPeriod.getCheckedRadioButtonId();
        String periodPath = "";

        if (selectedPeriodId == R.id.radioToday) {
            periodPath = ""; // сегодня – ничего не добавляем
        } else if (selectedPeriodId == R.id.radioTomorrow) {
            periodPath = "tomorrow";
        } else if (selectedPeriodId == R.id.radio3Days) {
            periodPath = "3-days";
        } else if (selectedPeriodId == R.id.radio10Days) {
            periodPath = "10-days";
        }

        // Формируем URL
        String baseUrl = "https://www.gismeteo.ru/weather-" + selectedCity.slug + "-" + selectedCity.code + "/";
        return baseUrl + (periodPath.isEmpty() ? "" : periodPath + "/");
    }

    // Вспомогательный класс для города
    private static class CityInfo {
        String name; // для информации (не используется)
        String slug;
        int code;

        CityInfo(String name, String slug, int code) {
            this.name = name;
            this.slug = slug;
            this.code = code;
        }
    }
}
