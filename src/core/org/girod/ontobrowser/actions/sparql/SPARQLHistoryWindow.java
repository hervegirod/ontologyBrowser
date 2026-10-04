/*
Copyright (c) 2026 Hervé Girod
All rights reserved.

Redistribution and use in source and binary forms, with or without
modification, are permitted provided that the following conditions are met:

1. Redistributions of source code must retain the above copyright notice, this
   list of conditions and the following disclaimer.

2. Redistributions in binary form must reproduce the above copyright notice,
   this list of conditions and the following disclaimer in the documentation
   and/or other materials provided with the distribution.

3. Neither the name of the copyright holder nor the names of its
   contributors may be used to endorse or promote products derived from
   this software without specific prior written permission.

THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.

Alternatively if you have any questions about this project, you can visit
the project website at the project page on https://github.com/hervegirod/ontologyBrowser
 */
package org.girod.ontobrowser.actions.sparql;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import org.girod.ontobrowser.actions.sparql.SparqlHistory.SparqlQuery;

/**
 * A panel that present the SPARQL history.
 *
 * @since 0.21
 */
public class SPARQLHistoryWindow extends JFrame {
   private JList<SparqlQuery> list;
   private final SparqlHistory history = SparqlHistory.getInstance();
   private final List<SPARQLHistoryWindowListener> listeners = new ArrayList<>();

   /**
    * Constructor.
    *
    */
   public SPARQLHistoryWindow() {
      super();
      this.setTitle("SPARQL History");
      this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      createPanel();
   }

   public void addHistoryWindowListener(SPARQLHistoryWindowListener listener) {
      listeners.add(listener);
   }

   private void fireListeners(String sparql) {
      Iterator<SPARQLHistoryWindowListener> it = listeners.iterator();
      while (it.hasNext()) {
         SPARQLHistoryWindowListener listener = it.next();
         listener.selectQuery(sparql);
      }
   }

   private void createPanel() {
      Vector<SparqlQuery> v = new Vector<>();
      Iterator<SparqlHistory.SparqlQuery> it = history.getQueries().iterator();
      while (it.hasNext()) {
         v.add(it.next());
      }
      list = new JList<>(v);
      list.setCellRenderer(new HistoryListRenderer());
      Container pane = this.getContentPane();
      pane.setLayout((new BorderLayout()));
      JScrollPane scroll = new JScrollPane(list);
      Dimension d = scroll.getPreferredSize();
      scroll.setPreferredSize(new Dimension(300, d.height));
      pane.add(scroll, BorderLayout.CENTER);
      list.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            if (e.getClickCount() == 2 && e.getButton() == MouseEvent.BUTTON1) {
               ListSelectionModel selModel = list.getSelectionModel();
               if (selModel.getMinSelectionIndex() != -1 && selModel.getMaxSelectionIndex() == selModel.getMinSelectionIndex()) {
                  String sparql = history.getQuery(selModel.getMinSelectionIndex()).getSparql();
                  fireListeners(sparql);
               }
            }
         }
      });

      JPanel optionsPanel = new JPanel();
      JButton okButton = new JButton("OK");
      okButton.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            dispose();
         }
      });
      optionsPanel.add(okButton);
      pane.add(optionsPanel, BorderLayout.SOUTH);
      this.pack();
   }

   private class HistoryListRenderer extends DefaultListCellRenderer {
      public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
         JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
         SparqlQuery query = history.getQuery(index);
         label.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY));
         if (query.isValid()) {
            label.setForeground(Color.BLACK);
         } else {
            label.setForeground(Color.RED);
         }
         return label;
      }
   }
}
