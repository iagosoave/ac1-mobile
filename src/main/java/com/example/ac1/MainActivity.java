package com.example.ac1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etTitulo, etAutor;
    CheckBox cbLido;
    Button btnAdicionar;
    TextView tvLista;
    StringBuilder livrosCadastrados = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitulo = findViewById(R.id.etTitulo);
        etAutor = findViewById(R.id.etAutor);
        cbLido = findViewById(R.id.cbLido);
        btnAdicionar = findViewById(R.id.btnAdicionar);
        tvLista = findViewById(R.id.tvLista);

        btnAdicionar.setOnClickListener(v -> adicionarLivro());
    }

    private void adicionarLivro() {
        String titulo = etTitulo.getText().toString().trim();
        String autor = etAutor.getText().toString().trim();

        if (titulo.isEmpty()) {
            Toast.makeText(this, "O campo Título é obrigatório.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (autor.isEmpty()) {
            Toast.makeText(this, "O campo Autor é obrigatório.", Toast.LENGTH_SHORT).show();
            return;
        }

        String status = cbLido.isChecked() ? "Lido" : "Não lido";

        livrosCadastrados.append("Título: ").append(titulo).append("\n");
        livrosCadastrados.append("Autor: ").append(autor).append("\n");
        livrosCadastrados.append("Status: ").append(status).append("\n\n");

        tvLista.setText(livrosCadastrados.toString());

        etTitulo.setText("");
        etAutor.setText("");
        cbLido.setChecked(false);
        etTitulo.requestFocus();
    }
}