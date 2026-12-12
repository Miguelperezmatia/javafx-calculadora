package com.miguelpm.altum;
import atlantafx.base.theme.CupertinoDark;
import atlantafx.base.theme.CupertinoLight;
import atlantafx.base.theme.Dracula;
import atlantafx.base.theme.Theme;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.text.MessageFormat;
import java.util.ResourceBundle;

public class MainController implements Initializable
{
    @FXML private TextField textfieldNumber1, textfieldNumber2;
    @FXML private ComboBox<Option> comboboxOperation, comboboxTheme;
    @FXML private Button buttonCalculate;
    @FXML private Label labelTittle, labelResult;

    private ResourceBundle bundle;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        this.bundle = resourceBundle;
        labelTittle.requestFocus();

        /*
            Las operaciones usan el archivo de idiomas (bundle.getString) para traducir palabras como "Sumar",
            "Restar", etc., según el idioma
        */
        Option optionAdd = new Option("add", bundle.getString("option.add"));
        Option optionSubstract = new Option("substract",  bundle.getString("option.substract"));
        Option optionMultiply = new Option("multiply",  bundle.getString("option.multiply"));
        Option optionDivide = new Option("divide",  bundle.getString("option.divide"));

        Option optionTheme1 = new Option("theme1", "CupertinoLight");
        Option optionTheme2 = new Option("theme2", "CupertinoDark");
        Option optionTheme3 = new Option("theme3", "Dracula");

        comboboxTheme.getItems().addAll(optionTheme1, optionTheme2, optionTheme3);
        comboboxOperation.getItems().addAll(optionAdd, optionSubstract, optionMultiply, optionDivide);

        textfieldNumber1.textProperty().addListener(_ -> checkValues());
        textfieldNumber2.textProperty().addListener(_ -> checkValues());
        comboboxOperation.valueProperty().addListener(_ -> checkValues());
        comboboxTheme.valueProperty().addListener(_ ->
        {
            Option newOption = comboboxTheme.getValue();

            Theme newTheme = switch (newOption.getKEY().toString())
            {
                case "theme1" -> new CupertinoLight();
                case "theme2" -> new CupertinoDark();
                case "theme3" -> new Dracula();
                default -> null;
            };

            Application.setUserAgentStylesheet(newTheme.getUserAgentStylesheet());
        });

        //  Acción donde se calcula
        buttonCalculate.setOnAction(_ -> {

            int number1 = Integer.parseInt(textfieldNumber1.getText());
            int number2 = Integer.parseInt(textfieldNumber2.getText());

            String operation = comboboxOperation.getValue().getKEY();

            //  Evita que la aplicación falle al dividir entre cero
            if (operation.equals("divide") && number2 == 0)
            {
                labelResult.setText(bundle.getString("label.error.divzero"));
                return;
            }

            int resultado = switch (operation)
            {
                case "add"          -> number1 + number2;
                case "substract"    -> number1 - number2;
                case "multiply"     -> number1 * number2;
                case "divide"       -> number1 / number2;
                default             -> 0;
            };

            labelResult.setText(MessageFormat.format(bundle.getString("label.result"),resultado));

        });
    }

    //  Habilita o deshabilita el botón
    private void checkValues()
    {
        boolean validCombo = comboboxOperation.getValue() != null;
        boolean validTextfield = false;

        try
        {
            Integer.parseInt(textfieldNumber1.getText());
            Integer.parseInt(textfieldNumber2.getText());

            validTextfield = true;

        } catch (Exception _)
        {

        }

        buttonCalculate.setDisable(!(validCombo && validTextfield));
    }

}