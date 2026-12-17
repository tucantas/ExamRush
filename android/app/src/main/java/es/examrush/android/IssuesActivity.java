package es.examrush.android;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import static es.examrush.android.ApiModels.*;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/** Listado de las denuncias que hay (GET /issue). */
public class IssuesActivity extends AppCompatActivity {
    private LinearLayout rows;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout page = Ui.page(this);
        page.addView(Ui.text(this, "Denuncias realizadas"));
        var back = Ui.button(this, "Volver");
        back.setOnClickListener(v -> finish());
        page.addView(back);
        ScrollView scroll = new ScrollView(this);
        rows = new LinearLayout(this);
        rows.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(rows, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        page.addView(scroll);
        setContentView(page);
        load();
    }

    private void load() {
        rows.addView(Ui.text(this, "Cargando…"));
        ApiClient.api().issues().enqueue(new Callback<List<Issue>>() {
            @Override public void onResponse(Call<List<Issue>> call, Response<List<Issue>> response) {
                rows.removeAllViews();
                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(IssuesActivity.this, "Error HTTP " + response.code(), Toast.LENGTH_LONG).show();
                    return;
                }
                for (Issue issue : response.body())
                    rows.addView(Ui.text(IssuesActivity.this,
                            issue.date + " · " + issue.title + "\n" + issue.message + "\n(" + issue.sender + ")"));
            }
            @Override public void onFailure(Call<List<Issue>> call, Throwable t) {
                rows.removeAllViews();
                Toast.makeText(IssuesActivity.this, "No se pudo conectar con la API.", Toast.LENGTH_LONG).show();
            }
        });
    }
}
