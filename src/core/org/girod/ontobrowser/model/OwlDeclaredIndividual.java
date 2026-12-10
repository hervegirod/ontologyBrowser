/*
Copyright (c) 2021, 2023, 2026 Hervé Girod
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
package org.girod.ontobrowser.model;

import java.util.Map;
import org.apache.jena.ontology.Individual;

/**
 * Represents a declared Individual.
 *
 * @version 0.22
 */
public class OwlDeclaredIndividual extends OwlIndividual<Individual> {
   
   public OwlDeclaredIndividual(Individual individuall, OwlSchema schema) {
      super(individuall, schema);
   }     
   
   public OwlDeclaredIndividual(Individual individuall, OwlSchema schema, String namespace) {
      super(individuall, schema, namespace);
   }      

   public OwlDeclaredIndividual(OwlClass parentClass, Individual individual, OwlSchema schema) {
      super(parentClass, individual, schema);
   }
   
   public OwlDeclaredIndividual(OwlClass parentClass, Individual individual, OwlSchema schema, String namespace) {
      super(parentClass, individual, schema, namespace);
   }   
   
   public OwlDeclaredIndividual(Map<ElementKey, OwlClass> parentClasses, Individual individual, OwlSchema schema) {
      super(parentClasses, individual, schema);
   }   
   
   public OwlDeclaredIndividual(Map<ElementKey, OwlClass> parentClasses, Individual individual, OwlSchema schema, String namespace) {
      super(parentClasses, individual, schema, namespace);
   }    
}
