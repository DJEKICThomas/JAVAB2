/* Permet de personnaliser l’apparence des colonnes du tableau */

package org.view;

import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableColumn;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class PatientTableColumnModel extends DefaultTableColumnModel {

    public PatientTableColumnModel() {
        addColumn(createColumn(0, 100, "Nr SIS"));
        addColumn(createColumn(1, 100, "Nom"));
        addColumn(createColumn(2, 100, "Prénom"));
        addColumn(createColumn(3, 120, "Date Naissance"));
        addColumn(createColumn(4, 50, "Sexe"));
        addColumn(createColumn(5, 150, "Note"));
    }

    private TableColumn createColumn(int index, int width, String title) {
        TableColumn column = new TableColumn(index, width);
        column.setHeaderValue(title);
        column.setResizable(false);

        // Centrer le contenu de la colonne Sexe
        if (index == 4) {
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            column.setCellRenderer(centerRenderer);
        }

        return column;
    }
}
