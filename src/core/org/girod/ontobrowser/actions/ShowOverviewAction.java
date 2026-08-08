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
package org.girod.ontobrowser.actions;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import org.apache.jena.ontology.Individual;
import org.apache.jena.ontology.OntClass;
import org.apache.jena.ontology.OntModel;
import org.apache.jena.ontology.OntProperty;
import org.apache.jena.rdf.model.StmtIterator;
import org.apache.jena.util.iterator.ExtendedIterator;
import org.girod.ontobrowser.model.OwlSchema;
import org.mdi.app.swing.DefaultMDIDialogBuilder;
import org.mdi.bootstrap.MDIApplication;
import org.mdi.bootstrap.MDIDialogType;
import org.mdi.bootstrap.swing.AbstractMDIAction;
import org.mdi.bootstrap.swing.GUIApplication;
import org.mdi.bootstrap.swing.MDIDialogBuilder;

/**
 * A Sparql action, which show a overview of the selected Ontology.
 *
 * @since 0.19
 */
public class ShowOverviewAction extends AbstractMDIAction {
   private final OwlSchema schema;
   private int countClasses = 0;
   private int countObjectProperties = 0;
   private int countDataProperties = 0;
   private int countAnnotations = 0;
   private int countIndividuals = 0;
   private int countIndividualsProperties = 0;

   /**
    * Constructor.
    *
    * @param app the application
    * @param schema the schema
    */
   public ShowOverviewAction(MDIApplication app, OwlSchema schema) {
      super(app, "Show Ontology Overview");
      this.schema = schema;
      this.setDescription("Show Ontology Overview", "Show Ontology Overview");
   }

   @Override
   public void run() throws Exception {
      OntModel ontModel = schema.getOntModel();
      ExtendedIterator classes = ontModel.listClasses();
      while (classes.hasNext()) {
         OntClass thisClass = (OntClass) classes.next();
         if (thisClass.getNameSpace() == null && thisClass.getLocalName() == null) {
            continue;
         }
         countClasses++;
      }
      ExtendedIterator properties = ontModel.listAllOntProperties();
      while (properties.hasNext()) {
         OntProperty thisProperty = (OntProperty) properties.next();
         if (thisProperty.isObjectProperty()) {
            countObjectProperties++;
         } else if (thisProperty.isDatatypeProperty()) {
            countDataProperties++;
         } else if (thisProperty.isResource()) {
            countAnnotations++;
         }
      }
      ExtendedIterator individuals = ontModel.listIndividuals();
      while (individuals.hasNext()) {
         Individual individual = (Individual) individuals.next();
         countIndividuals++;
         StmtIterator iterSmt = individual.listProperties();
         countIndividualsProperties += iterSmt.toList().size();
      }
   }

   @Override
   public void endAction() {
      GUIApplication gui = ((GUIApplication) app);
      DefaultMDIDialogBuilder builder = new DefaultMDIDialogBuilder("Ontology Overview");
      builder.addVerticalDialogPart("TBox", new JLabel("Classes: " + countClasses), new JLabel("Object Properties: " + countObjectProperties),
              new JLabel("Data Properties: " + countDataProperties), new JLabel("Data Properties: " + countDataProperties),
              new JLabel("Annotations: " + countAnnotations));
      builder.addVerticalDialogPart("ABox", new JLabel("Individuals: " + countIndividuals), new JLabel("Individuals Properties: " + countIndividualsProperties));      
      gui.showDialog(builder, MDIDialogType.UNIQUE_INSTANCE);
   }
}
