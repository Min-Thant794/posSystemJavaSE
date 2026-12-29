/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.ui;

import com.minthanttun.possystem.dto.ItemResponse;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import javax.swing.AbstractCellEditor;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author minthanttun
 */
public class ItemGrid {
    private static final Map<byte[], Icon> ICONS = new WeakHashMap<>();

    public static void show(JTable table, List<ItemResponse> items,
                            int columns, Consumer<ItemResponse> onAdd) {
        if (table.isEditing()) {
            table.getCellEditor().cancelCellEditing();
        }

        int rows = (items.size() + columns - 1) / columns;
        DefaultTableModel model = new DefaultTableModel(rows, columns) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return getValueAt(row, col) != null;
            }
        };
        for (int i = 0; i < items.size(); i++) {
            model.setValueAt(items.get(i), i / columns, i % columns);
        }

        table.setModel(model);
        table.setDefaultRenderer(Object.class, new CardRenderer());
        table.setDefaultEditor(Object.class, new CardEditor(onAdd));
        table.setTableHeader(null);
        table.setRowHeight(285);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setBackground(Color.WHITE);
        table.setFillsViewportHeight(true);
    }

    // One product card: image, name, price, button
    private static class Card extends JPanel {
        private final JLabel image = new JLabel("", SwingConstants.CENTER);
        private final JLabel name = new JLabel();
        private final JTextArea description = new JTextArea();
        private final JLabel price = new JLabel();
        private final JButton button = new JButton("Add to Cart");
        private ItemResponse item;

        Card() {
            super(new BorderLayout(0, 6));
            setBackground(Color.WHITE);
            setBorder(new CompoundBorder(
                    new EmptyBorder(5, 5, 5, 5),
                    new CompoundBorder(
                            new LineBorder(new Color(225, 230, 240), 1, true),
                            new EmptyBorder(8, 8, 8, 8))));

            name.setFont(new Font("SansSerif", Font.PLAIN, 14));
            
            description.setFont(new Font("SansSerif", Font.PLAIN, 12));
            description.setForeground(Color.GRAY);
            description.setLineWrap(true);
            description.setWrapStyleWord(true);
            description.setEditable(false);
            description.setFocusable(false);
            description.setOpaque(false);
            description.setBorder(null);
            description.setPreferredSize(new Dimension(0, 54));
            
            price.setFont(new Font("SansSerif", Font.BOLD, 14));

            button.setBackground(new Color(37, 99, 235));
            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    button.setCursor(Cursor.getDefaultCursor());
                }
            });
            button.setForeground(Color.WHITE);
            button.setContentAreaFilled(false);
            button.setOpaque(true);
            button.setBorder(new EmptyBorder(8, 8, 8, 8));
            button.setFocusPainted(false);

            JPanel priceAndButton = new JPanel(new GridLayout(2, 1, 0, 2));
            priceAndButton.setOpaque(false);
            priceAndButton.add(price);
            priceAndButton.add(button);

            JPanel bottom = new JPanel(new BorderLayout(0, 2));
            bottom.setOpaque(false);
            bottom.add(name, BorderLayout.NORTH);
            bottom.add(description, BorderLayout.CENTER);
            bottom.add(priceAndButton, BorderLayout.SOUTH);

            add(image, BorderLayout.CENTER);
            add(bottom, BorderLayout.SOUTH);
        }

        void setItem(ItemResponse item) {
            this.item = item;
            name.setText(item.name());
            
            description.setText(item.description());
            
            price.setText(String.format("$%.2f", item.price()));
            image.setIcon(loadIcon(item.image()));
        }
    }

    // Converts and scales each image only once
    private static Icon loadIcon(byte[] data) {
        if (data == null || data.length == 0) {
            return null;
        }
        return ICONS.computeIfAbsent(data, d -> {
            ImageIcon icon = new ImageIcon(d);
            if (icon.getIconWidth() <= 0) {
                return null;
            }
            double scale = Math.min(120.0 / icon.getIconWidth(),
                                    110.0 / icon.getIconHeight());
            return new ImageIcon(icon.getImage().getScaledInstance(
                    Math.max(1, (int) (icon.getIconWidth() * scale)),
                    Math.max(1, (int) (icon.getIconHeight() * scale)),
                    Image.SCALE_SMOOTH));
        });
    }

    // Draws the cards
    private static class CardRenderer implements TableCellRenderer {
        private final Card card = new Card();
        private final JPanel empty = new JPanel();

        CardRenderer() {
            empty.setBackground(Color.WHITE);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean selected, boolean focus, int row, int col) {
            if (value == null) {
                return empty;
            }
            card.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            card.setItem((ItemResponse) value);
            return card;
        }
    }

    // Makes the button respond to clicks
    private static class CardEditor extends AbstractCellEditor implements TableCellEditor {
        private final Card card = new Card();

        CardEditor(Consumer<ItemResponse> onAdd) {
            card.button.addActionListener(e -> {
                ItemResponse clicked = card.item;
                stopCellEditing();
                onAdd.accept(clicked);
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean selected, int row, int col) {
            card.setItem((ItemResponse) value);
            return card;
        }

        @Override
        public Object getCellEditorValue() {
            return card.item;
        }
    }
}
