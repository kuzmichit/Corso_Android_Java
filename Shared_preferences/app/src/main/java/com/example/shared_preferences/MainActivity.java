// Note
/*     Cos'è SharedPreferences?
        È un sistema di archiviazione locale e leggera usato per salvare coppie chiave/valore (key-value), in formato XML, in modo persistente (cioè anche dopo la chiusura o riavvio dell'app).
        ✅ Quando si usa?
        Usa SharedPreferences quando vuoi salvare piccoli dati come:
        ⚙️ Impostazioni utente (es. modalità scura)
        👤 Dati utente leggeri (es. nome, email, login)
        🔘 Preferenze (es. lingua selezionata, notifiche attive)
        📍 Ultima schermata visitata
        🧪Flag booleani (es. "tutorial visto: true")
 */

package com.example.shared_preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        SharedPreferences sharedPreferences = this.getSharedPreferences("my_preferences", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

//        editor.putString("my_string", "new Hello World!");  // aggiungere una nuova stringa
        editor.remove("my_string");  // eliminare una stringa
        editor.apply();

        textView = findViewById(R.id.textView);
        textView.setText(sharedPreferences.getString("my_string", "Default Value"));

    }
}