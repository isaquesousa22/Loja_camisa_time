package br.com.etecia.myapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ListaProdutosActivity extends AppCompatActivity {

    RecyclerView idListaProdutos;
    List<Produtos> lstProdutos;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.lista_produtos_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //criando um array que vai carregar a lista de produtos
        lstProdutos = new ArrayList<>();
        lstProdutos.add(new Produtos("1° Camisa Santos 2011", R.drawable.santos));
        lstProdutos.add(new Produtos("1° Camisa Vasco 2000 SBT", R.drawable.vasco));
        lstProdutos.add(new Produtos("3° Camisa Corinthians 2024", R.drawable.sccp));
        lstProdutos.add(new Produtos("3° Camisa São Paulo 2025", R.drawable.spfc));
        lstProdutos.add(new Produtos("1° Camisa Manchester United 2007/2008", R.drawable.united));
        lstProdutos.add(new Produtos("1° Camisa Barcelona 2008/2009", R.drawable.barca));
        lstProdutos.add(new Produtos("1° Camisa Chelsea 2015/2016", R.drawable.chelsea));
        lstProdutos.add(new Produtos("", R.drawable.psg));

        idListaProdutos = findViewById(R.id.idListaProdutos);

        //tipo de layout
        idListaProdutos.setLayoutManager(new GridLayoutManager(getApplicationContext(),2));

        //instânciar o adaptador
        AdaptadorProdutos adapter = new
                AdaptadorProdutos(getApplicationContext(),
                lstProdutos);

        idListaProdutos.hasFixedSize();

        idListaProdutos.setAdapter(adapter);
    }
}