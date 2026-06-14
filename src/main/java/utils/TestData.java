package utils;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * Carga datos de prueba desde TXT.
 */
public class TestData {

    /**
     * Lee el TXT de prueba.
     *
     * @return lista observable
     */
    public static ObservableList<String>
    loadTxtData() {

        ObservableList<String> data =
                FXCollections.observableArrayList();

        try {

            InputStream input =
                    TestData.class
                            .getResourceAsStream(
                                    "/data/contactos.txt"
                            );

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    input
                            )
                    );

            String line;

            int index = 0;

            while ((line =
                    reader.readLine()) != null) {

                String[] values =
                        line.split(",");

                data.add(
                        index
                        + " - "
                        + values[0]
                        + " - "
                        + values[1]
                        + " - "
                        + values[2]
                );

                index++;
            }

        } catch (Exception e) {

            System.out.println(
                    "Error cargando TXT"
            );

            e.printStackTrace();
        }

        return data;
    }
}