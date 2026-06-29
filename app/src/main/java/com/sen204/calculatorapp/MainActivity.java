package com.sen204.calculatorapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.*;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity
        extends AppCompatActivity {

    TextView input;

    String expression = "";

    String[] buttons = {

            "AC","⌫","(",")",

            "sin","cos","tan","√",

            "log","ln","^","!",

            "7","8","9","÷",

            "4","5","6","×",

            "1","2","3","-",

            "π","0",".","+",

            "e","%","="
    };

    @Override
    protected void onCreate(Bundle state){

        super.onCreate(state);

        setContentView(
                R.layout.activity_main
        );

        input =
                findViewById(
                        R.id.input
                );

        GridLayout grid =
                findViewById(
                        R.id.grid
                );

        createButtons(grid);

    }

    private void createButtons(
            GridLayout grid
    ){

        for(String label : buttons){

            Button btn =
                    new Button(this);

            btn.setText(label);
            btn.setTextSize(22);
            btn.setAllCaps(false);
            btn.setBackgroundResource(R.drawable.button_bg);
            btn.setTextColor(Color.WHITE);

        // Equal width
            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams();
            params.width = 0;
        // Share row width equally
            params.columnSpec =
                    GridLayout.spec(
                            GridLayout.UNDEFINED,
                            1f
                    );

            btn.setLayoutParams(params);

// Fixed height
            btn.setMinHeight(170);

            btn.setOnClickListener(
                    v -> handle(label)
            );

            grid.addView(btn);

        }

    }

    private void handle(
            String value
    ){

        switch(value){

            case "AC":

                expression="";

                break;

            case "⌫":

                if(expression.length()>0){

                    expression=
                            expression.substring(
                                    0,
                                    expression.length()-1
                            );

                }

                break;

            case "=":

                calculate();

                return;

            case "÷":

                expression+="/";

                break;

            case "×":

                expression+="*";

                break;

            case "π":

                expression+=Math.PI;

                break;

            case "e":

                expression+=Math.E;

                break;

            case "√":

                expression+="sqrt(";

                break;

            case "sin":

                expression+="sin(";

                break;

            case "cos":

                expression+="cos(";

                break;

            case "tan":

                expression+="tan(";

                break;

            case "log":

                expression+="log(";

                break;

            case "ln":

                expression+="log(";

                break;

            case "!":

                factorial();

                return;

            default:

                expression+=value;

        }

        update();

    }

    private void update(){

        if(expression.isEmpty()){

            input.setText("0");
        }

        else{

            input.setText(
                    expression
            );

        }

    }

    @SuppressLint("SetTextI18n")
    private void calculate(){

        try{

            Expression exp =

                    new ExpressionBuilder(
                            expression
                    )

                            .build();

            double result =
                    exp.evaluate();

            expression =
                    String.valueOf(
                            result
                    );
            update();
        }
        catch(Exception e){

            input.setText(
                    "Error"
            );
        }
    }

    @SuppressLint("SetTextI18n")
    private void factorial(){

        try{

            int n = Integer.parseInt(
                    expression
            );

            int result=1;

            for(int i=2;i<=n;i++){

                result*=i;
            }
            expression =
                    String.valueOf(
                            result
                    );
            update();
        }
        catch(Exception e){
            input.setText(
                    "Error"
            );
        }
    }
}