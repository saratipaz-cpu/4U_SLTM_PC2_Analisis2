package com.example.appoperaciones;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

//Librerias nuevas
// Utilizadas para la manipulación de objetos
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    private EditText et1;
    private EditText et2;
    private TextView tv1;

    // Para la clase Button no es necesario definir un atributo.
    //En el metodo onCreate debemos enlazar estas variables con los objetos definidos
    //en el archivo XML, esto se hace llamando al metodo findViewById:
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //Definimos tres variables, dos de tipo EditText y finalmente una de tipo TextView
        //(estas dos clases se declaran en el paquete android.widget, es necesario importar
        //dichas clases para poder definir las variables de dichas clases, la forma más fácil
        //de importar las clases es una vez que definimos el objeto

        // Los nombres deben de coincidir con los id
        et1=findViewById(R.id.et1);
        et2=findViewById(R.id.et2);
        tv1=findViewById(R.id.tv1);
    }

    // este metodo se ejecutara cuando se presione el boton
    // Finalmente implementaremos la lógica para sumar los dos valores ingresados en
    //los controles EditText:
    public void sumar(View view) {
        String valor1=et1.getText().toString(); //Define la variable
        String valor2=et2.getText().toString(); //Define la variable
        int nro1=Integer.parseInt(valor1); // Cambia de string a int
        int nro2=Integer.parseInt(valor2); // Cambia de string a int
        int suma=nro1+nro2; // Realiza la operacion
        String resu=String.valueOf(suma); // Vuelve la variable a String
        tv1.setText(resu); // muestra el resultado
    }
    // este metodo se ejecutara cuando se presione el boton
    public void restar(View view) {
        String valor1=et1.getText().toString();//Define la variable
        String valor2=et2.getText().toString();//Define la variable
        int nro1=Integer.parseInt(valor1); // Cambia de string a int
        int nro2=Integer.parseInt(valor2); // Cambia de string a int
        int resta=nro1-nro2; // Realiza la operacion
        String resu=String.valueOf(resta); // Vuelve la variable a String
        tv1.setText(resu); // muestra el resultado

    }
    // este metodo se ejecutara cuando se presione el boton
    public void multiplicar(View view) {
        String valor1=et1.getText().toString();//Define la variable
        String valor2=et2.getText().toString();//Define la variable
        int nro1=Integer.parseInt(valor1); // Cambia de string a int
        int nro2=Integer.parseInt(valor2); // Cambia de string a int
        int multiplicar=nro1*nro2; // Realiza la operacion
        String resu=String.valueOf(multiplicar); // Vuelve la variable a String
        tv1.setText(resu); // muestra el resultado
    }

    // este metodo se ejecutara cuando se presione el boton
    public void dividir(View view) {
        String valor1=et1.getText().toString();//Define la variable
        String valor2=et2.getText().toString();//Define la variable
        double nro1=Double.parseDouble(valor1); // Cambia de string a int
        double nro2=Double.parseDouble(valor2); // Cambia de string a int
        double dividir=nro1/nro2; // Realiza la operacion
        String resu=String.valueOf(dividir); // Vuelve la variable a String
        tv1.setText(resu); // muestra el resultado
    }

    // metodo utilizado para limpiar los campos
    public void limpiar(View view){
        et1.setText(" ");
        et2.setText(" ");
        tv1.setText(" ");
    }

    // metodo para salir de la aplicacion
    public void salir(View view){
        System.exit(0);
    }
}