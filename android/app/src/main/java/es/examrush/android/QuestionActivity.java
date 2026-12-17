package es.examrush.android;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import static es.examrush.android.ApiModels.*;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class QuestionActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout page = Ui.page(this);
        page.addView(Ui.text(this, "Enviar una consulta"));
        var back = Ui.button(this, "Volver");
        page.addView(back);
        back.setOnClickListener(v -> finish());
        var title = Ui.input(this, "Asunto: ");
        var message = Ui.input(this, "Tu consulta");
        page.addView(title);
        page.addView(message);
        var submit = Ui.button(this, "Enviar");
        page.addView(submit);
        submit.setOnClickListener(v -> {

            String asunto = title.getText().toString().trim();
            String mensaje = message.getText().toString().trim();

            if (asunto.isEmpty() || mensaje.isEmpty()) {
                Toast.makeText(
                        this,
                        "Escribe el asunto y la consulta.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            String date = new SimpleDateFormat(
                    "yyyy-MM-dd HH:mm"
            ).format(new Date());

            Question question = new Question(
                    date,
                    asunto,
                    mensaje,
                    SessionStore.playerName(this)
            );

            ApiProgress.enqueue(
                    this,
                    ApiClient.api().sendQuestion(question),
                    new Callback<Question>() {

                        @Override
                        public void onResponse(
                                Call<Question> call,
                                Response<Question> response
                        ) {
                            if (response.isSuccessful()) {

                                Toast.makeText(
                                        QuestionActivity.this,
                                        "Enviado correctamente",
                                        Toast.LENGTH_SHORT
                                ).show();

                                finish();

                            } else {
                                Toast.makeText(
                                        QuestionActivity.this,
                                        Ui.errorMessage(response),
                                        Toast.LENGTH_LONG
                                ).show();
                            }
                        }

                        @Override
                        public void onFailure(
                                Call<Question> call,
                                Throwable error
                        ) {
                            Toast.makeText(
                                    QuestionActivity.this,
                                    "Error de conexión con la API",
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    }
            );
        });

        setContentView(page);
    }
}
