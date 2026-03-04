package com.example.azkary;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends BaseActivity {
    TextView tvCategoryTitle;
    RecyclerView recyclerZikr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);
        Button btnBackCategory = findViewById(R.id.btnBackCategory);
        btnBackCategory.setOnClickListener(v -> finish());
        applyTheme();

        tvCategoryTitle = findViewById(R.id.tvCategoryTitle);
        recyclerZikr = findViewById(R.id.recyclerZikr);
        recyclerZikr.setLayoutManager(new LinearLayoutManager(this));
        Intent intent = getIntent();
        String category = intent.getStringExtra("category");
        List<Zikr> zikrList = new ArrayList<>();

        if (category != null) {

            switch (category) {

                case "morning":
                    tvCategoryTitle.setText("أذكار الصباح");

                    zikrList.add(new Zikr("أصبحنا وأصبح الملك لله والحمدلله وحده لا شريك له له الملك وله الحمد وهو على كل شيء قدير", 1));
                    zikrList.add(new Zikr("اللهم بك أصبحنا وبك أمسينا وبك نحيا و بك نموت و اليك النشور", 1));
                    zikrList.add(new Zikr("رضيت بالله ربًا وبالإسلام دينًا وبمحمد نبيًا", 3));
                    zikrList.add(new Zikr("أعوذ بكلمات الله التامات من شر ما خلق", 7));
                    break;

                case "evening":
                    tvCategoryTitle.setText("أذكار المساء");
                    zikrList.add(new Zikr("أمسينا وأمسى الملك لله والحمدلله وحده لا شريك له له الملك وله الحمد وهو على كل شيء قدير", 1));
                    zikrList.add(new Zikr("اللهم بك أمسينا وبك أصبحنا وبك نحيا و بك نموت و اليك المصير", 1));
                    zikrList.add(new Zikr("أعوذ بكلمات الله التامات من شر ما خلق", 7));
                    break;

                case "sleep":
                    tvCategoryTitle.setText("أذكار النوم");

                    zikrList.add(new Zikr("باسمك ربي وضعت جنبي وبك أرفعه ", 1));
                    zikrList.add(new Zikr("اللهم قني عذابك يوم تبعث عبادك ", 1));
                    zikrList.add(new Zikr("سبحان الله ", 33));
                    zikrList.add(new Zikr("الحمد لله ", 33));
                    zikrList.add(new Zikr("الله أكبر ", 34));
                    zikrList.add(new Zikr("لا اله الا الله وحده لا شريك له له الملك وله الحمد يحيي ويميت و هو على كل شيء قدير ", 1));
                    break;
                default:
                    tvCategoryTitle.setText("الأذكار");
                    break;
            }
        } else {
            tvCategoryTitle.setText("الأذكار");
        }
        ZikrAdapter adapter = new ZikrAdapter(this, zikrList);
        recyclerZikr.setAdapter(adapter);
    }
}