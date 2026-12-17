package es.examrush.android;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import static es.examrush.android.ApiModels.*;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/** Formulario para denunciar un abuso (POST /issue). */
public class IssueActivity extends AppCompatActivity {
    private EditText title, message;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout page = Ui.page(this);
        page.addView(Ui.text(this, "Denunciar un abuso"));
        title = Ui.input(this, "Título");
        message = Ui.input(this, "Describe lo que ha pasado");
        page.addView(title);
        page.addView(message);
        var send = Ui.button(this, "Enviar denuncia");
        send.setOnClickListener(v -> send());
        page.addView(send);
        var list = Ui.button(this, "Ver denuncias");
        list.setOnClickListener(v -> startActivity(new Intent(this, IssuesActivity.class)));
        page.addView(list);
        var back = Ui.button(this, "Volver");
        back.setOnClickListener(v -> finish());
        page.addView(back);
        setContentView(page);
    }

    private void send() {
        String t = title.getText().toString().trim();
        String m = message.getText().toString().trim();
        if (t.isEmpty() || m.isEmpty()) {
            Toast.makeText(this, "Rellena el título y la descripción.", Toast.LENGTH_SHORT).show();
            return;
        }
        String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        String sender = SessionStore.playerName(this);
        Issue issue = new Issue(date, t, m, sender);

        ApiClient.api().sendIssue(issue).enqueue(new Callback<Void>() {
            @Override public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(IssueActivity.this, "Denuncia enviada.", Toast.LENGTH_SHORT).show();
                    title.setText("");
                    message.setText("");
                } else {
                    Toast.makeText(IssueActivity.this, "Error HTTP " + response.code(), Toast.LENGTH_LONG).show();
                }
            }
            @Override public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(IssueActivity.this, "No se pudo conectar con la API.", Toast.LENGTH_LONG).show();
            }
        });
    }
}
