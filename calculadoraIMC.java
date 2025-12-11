import java.text.DecimalFormat;
import javax.swing.JTextField;

private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {                                            
        double peso =  Double.parseDouble(txtPeso.getText());
        double altura = Double.parseDouble(txtAltura.getText());
        int sexo = cbSexo.getSelectedIndex();
        double imc = peso/(altura*altura);
        DecimalFormat df = new DecimalFormat("#.00");
        String imcFormatado = df.format(imc);
        String classificacao = "";
                
        switch(sexo){
            case 0:
                //Masculino
                if (imc < 20){
                    classificacao = "\nVocê está abaixo do normal";
                }
                else if (imc >= 20 && imc<=24.9){
                    classificacao = "\nVocê está normal";
                    }
                else if (imc >=25 && imc<=29.9){
                    classificacao = "\nVocê está na obesidade Leve";
                        }
                else if (imc >=30 && imc<=39.9){
                    classificacao = "\nVocê está na obesidade Moderada";
                            }
                else if (imc>=40){
                    classificacao = "\nVocê está na obesidade Mórbida";
                                }
                break;
            case 1:
                //Feminino
                if (imc < 19){
                    classificacao = "\nVocê está abaixo do normal";
                }
                else if (imc >= 19 && imc<=23.9){
                    classificacao = "\nVocê está normal";
                }
                else if (imc >=24 && imc<=28.9){
                    classificacao = "\nVocê está na obesidade Leve";
                }
                else if (imc >=29 && imc<=38.9){
                    classificacao = "\nVocê está na obesidade Moderada";
                }
                else if (imc>=39){
                    classificacao = "\nVocê está na obesidade Mórbida";
                }
                break; 
        }
        lblClassificacao.setText(classificacao);
        lblIMC.setText(""+imcFormatado);
    }                    