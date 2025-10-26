package com.example.calshitator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button button1, button2, button3, button4, button5, button6, button7, button8, button9, button0;
    Button add, subtract, multiply, divide, equals, decimaladder, clear;
    TextView results;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.gridLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        results = findViewById(R.id.result);

        button0=findViewById(R.id.button0);
        button1=findViewById(R.id.button1);
        button2=findViewById(R.id.button2);
        button3=findViewById(R.id.button3);
        button4=findViewById(R.id.button4);
        button5=findViewById(R.id.button5);
        button6=findViewById(R.id.button6);
        button7=findViewById(R.id.button7);
        button8=findViewById(R.id.button8);
        button9=findViewById(R.id.button9);
        add=findViewById(R.id.add);
        subtract=findViewById(R.id.subtract);
        multiply=findViewById(R.id.multiply);
        divide=findViewById(R.id.divide);
        equals=findViewById(R.id.equals);
        decimaladder=findViewById(R.id.decimaladder);
        clear=findViewById(R.id.clear);

        // Button 0
        button0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "0");
            }
        });

        // Button 1
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "1");
            }
        });

        // Button 2
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "2");
            }
        });

        // Button 3
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "3");
            }
        });

        // Button 4
        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "4");
            }
        });

        // Button 5
        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "5");
            }
        });

        // Button 6
        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "6");
            }
        });

        // Button 7
        button7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "7");
            }
        });

        // Button 8
        button8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "8");
            }
        });

        // Button 9
        button9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "9");
            }
        });

        // Decimal
        decimaladder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + ".");
            }
        });

        // Add
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "+");
            }
        });

        // Subtract
        subtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "-");
            }
        });

        // Multiply
        multiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "*");
            }
        });

        // Divide
        divide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText(results.getText() + "/");
            }
        });

        // Clear
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                results.setText("");
            }
        });

        // Equals
        equals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    // Get the expression from the TextView.
                    String expression = results.getText().toString();
                    // Evaluate the expression using our parser.
                    double result = evaluate(expression);
                    // Display the result.
                    results.setText(String.valueOf(result));
                } catch (Exception e) {
                    // If anything goes wrong (e.g., bad syntax), display "Error".
                    results.setText("Error");
                }
            }
        });
    }

    /**
     * A simple expression evaluator that handles +, -, *, / and respects order of operations.
     * This is implemented using a recursive descent parser.
     * @param str The mathematical expression to evaluate.
     * @return The result of the evaluation.
     */
    public static double evaluate(final String str) {
        // We use an anonymous object to create a temporary environment for our parser.
        // This allows us to have state (like our position in the string) without creating a full separate class.
        return new Object() {
            int pos = -1, ch;

            // Move to the next character in the string.
            void nextChar() {
                // This is a more readable version of the original ternary operator.
                // It increments our position in the string, then checks if we're past the end.
                if (++pos < str.length()) {
                    // If we're not past the end, get the character at the new position.
                    ch = str.charAt(pos);
                } else {
                    // If we are at the end, set ch to -1, our "end of string" marker.
                    ch = -1;
                }
            }

            // Check if the current character is what we expect, and if so, move to the next one.
            // This is used to "consume" characters as we parse them.
            boolean eat(int charToEat) {
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            // Handle the highest-precedence elements: numbers and unary operators.
            double parseFactor() {
                if (eat('+')) return parseFactor(); // unary plus
                if (eat('-')) return -parseFactor(); // unary minus

                double x;
                int startPos = this.pos;
                if ((ch >= '0' && ch <= '9') || ch == '.') { // Parse numbers (including decimals)
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(str.substring(startPos, this.pos));
                } else {
                    throw new RuntimeException("Unexpected: " + (char)ch);
                }

                return x;
            }

            // Handle multiplication and division. These have higher precedence than +/-.
            // The parser will evaluate factors first, then multiply/divide them.
            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if (eat('*')) x *= parseFactor(); // multiplication
                    else if (eat('/')) x /= parseFactor(); // division
                    else return x;
                }
            }
            
            // Handle addition and subtraction. These have the lowest precedence.
            // The parser will evaluate terms first, then add/subtract them.
            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if (eat('+')) x += parseTerm(); // addition
                    else if (eat('-')) x -= parseTerm(); // subtraction
                    else return x;
                }
            }

            // Main entry point for parsing. It kicks off the process and checks for errors at the end.
            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) throw new RuntimeException("Unexpected: " + (char)ch);
                return x;
            }
        }.parse();
    }
}
