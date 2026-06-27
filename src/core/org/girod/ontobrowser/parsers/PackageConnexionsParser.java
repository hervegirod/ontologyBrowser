/*
Copyright (c) 2025 Hervé Girod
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
package org.girod.ontobrowser.parsers;

import java.io.File;
import org.girod.ontobrowser.BrowserConfiguration;
import org.girod.ontobrowser.gui.PackageConnexionStyles;
import org.mdiutil.lang.HTMLColors;
import org.mdiutil.xml.XMLSAXParser;
import org.mdiutil.xml.swing.BasicSAXHandler;
import org.xml.sax.Attributes;

/**
 * This class allows to parse the content of the package connexions styles.
 *
 * @since 0.18
 */
public class PackageConnexionsParser {
   private final PackageConnexionStyles styles = new PackageConnexionStyles();

   public PackageConnexionsParser() {
   }

   public PackageConnexionStyles parse(File file) {
      BrowserConfiguration conf = BrowserConfiguration.getInstance();
      ConnexionsHandler handler = new ConnexionsHandler();
      XMLSAXParser parser = new XMLSAXParser(handler);
      parser.setSchema(conf.getPackageConnexionStylesSchema());
      parser.parse(file);
      return styles;
   }

   /**
    * Handle the parsing of XML connexions declaration.
    *
    * @since 0.20.21
    */
   public class ConnexionsHandler extends BasicSAXHandler {

      /** Create a new handler, which is able to parse an XML Application definition file.
       */
      public ConnexionsHandler() {
         super();
      }

      /**
       * Receive notification of the beginning of an element.
       * */
      @Override
      public void startElement(String uri, String localname, String qname, Attributes attr) {
         if (qname.equals("connexionStyles")) {
            parseStyles(attr);
         } else if (qname.equals("connexionType")) {
            parseStyle(attr);
         }
      }

      private void parseStyle(Attributes attr) {
         String color = "black";
         float width = 1f;
         int from = -1;

         for (int i = 0; i < attr.getLength(); i++) {
            String attrname = attr.getQName(i);
            String attrvalue = attr.getValue(i);
            if (attrname.equals("color")) {
               color = attrvalue;
            } else if (attrname.equals("from")) {
               try {
                  from = Integer.parseInt(attrvalue);
               } catch (NumberFormatException e) {
               }
            } else if (attrname.equals("width")) {
               try {
                  width = Float.parseFloat(attrvalue);
               } catch (NumberFormatException e) {
               }
            }
         }
         if (from != -1) {
            color = HTMLColors.decodeColor(color);
            if (color == null) {
               color = "black";
            }
            styles.addConnexionStyle(from, width, color);
         }
      }

      private void parseStyles(Attributes attr) {
         String color = "black";
         float width = 1f;
         boolean hasAttrs = false;

         for (int i = 0; i < attr.getLength(); i++) {
            String attrname = attr.getQName(i);
            String attrvalue = attr.getValue(i);
            if (attrname.equals("color")) {
               color = attrvalue;
               hasAttrs = true;
            } else if (attrname.equals("width")) {
               try {
                  width = Float.parseFloat(attrvalue);
                  hasAttrs = true;
               } catch (NumberFormatException e) {
               }
            }
         }
         if (hasAttrs) {
            styles.setDefaultStyle(width, color);
         }
      }
   }
}
