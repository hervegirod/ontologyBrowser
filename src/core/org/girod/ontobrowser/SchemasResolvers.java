/*
Copyright (c) 2023, 2024, 2026 Hervé Girod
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
the project website at the project page on https://github.com/hervegirod/owlToGraph
 */
package org.girod.ontobrowser;

import java.io.File;
import java.net.URL;
import org.apache.jena.riot.system.stream.JenaIOEnvironment;
import org.apache.jena.riot.system.stream.LocationMapper;
import org.mdiutil.lang.ResourceLoader;

/**
 * The schemas resolver.
 *
 * @version 0.22
 */
public class SchemasResolvers {
   private static SchemasResolvers resolvers = null;
   private static ResourceLoader loader = new ResourceLoader("org/girod/ontobrowser/standard");

   private SchemasResolvers() {
   }

   public static SchemasResolvers getInstance() {
      if (resolvers == null) {
         resolvers = new SchemasResolvers();
      }
      return resolvers;
   }

   /**
    * Set the alternate locations for schemas.
    */
   public void setAlternateLocations() {
      BrowserConfiguration conf = BrowserConfiguration.getInstance();
      setAlternateLocations(conf.getAlternateLocations(), conf.useBuiltinSchemas);
   }

   /**
    * Set the alternate locations for schemas.
    *
    * @param alternateLocations the schemas alternate locations
    * @param useBuiltinSchemas true fi built-in shcemas are used
    */
   public void setAlternateLocations(File[] alternateLocations, boolean useBuiltinSchemas) {
      LocationMapper mapper = new LocationMapper();
      JenaIOEnvironment.setGlobalLocationMapper(mapper);
      if (useBuiltinSchemas) {
         setBuiltinLocations(mapper);
      }
      if (alternateLocations != null && alternateLocations.length != 0) {
         for (int i = 0; i < alternateLocations.length; i++) {
            File schemaFile = alternateLocations[i];
            mapper.altMapping(schemaFile.toURI().toString());
         }
      }
   }

   private void addLocation(LocationMapper mapper, String uri, String fileName) {
      URL url = loader.getURL(fileName);
      mapper.addAltEntry(uri, url.toExternalForm());
   }

   private void setBuiltinLocations(LocationMapper mapper) {
      addLocation(mapper, "http://www.w3.org/2006/time#2016", "owl-time.owl");
      addLocation(mapper, "http://purl.org/dc/terms/", "dublin_core_terms.rdf");
      addLocation(mapper, "http://purl.org/dc/dcam/", "dublin_core_abstract_model.rdf");
      addLocation(mapper, "http://purl.org/dc/elements/1.1/", "dublin_core_elements.rdf");
      addLocation(mapper, "http://www.opengis.net/ont/geosparql#", "geo.ttl");
      addLocation(mapper, "http://www.w3.org/2004/02/skos/core/", "skos.rdf");
      addLocation(mapper, "http://purl.obolibrary.org/obo/bfo.owl", "bfo.owl");
      addLocation(mapper, "http://web.resource.org/cc/", "cc.rdf");
      addLocation(mapper, "http://xmlns.com/foaf/0.1/", "foaf.rdf");
      addLocation(mapper, "http://www.w3.org/ns/sosa/", "sosa.ttl");
      addLocation(mapper, "http://www.w3.org/ns/ssn/", "ssn.ttl");
      addLocation(mapper, "http://purl.org/vocab/vann/", "vann-vocab-20100607.rdf");
      addLocation(mapper, "http://purl.org/vocommons/voaf#", "voaf_v2.3.rdf");
      addLocation(mapper, "http://xmlns.com/wot/0.1/", "wot.rdf");
      addLocation(mapper, "http://purl.org/vocab/frbr/core#", "frbr-core-20050810.rdf");
   }
}
