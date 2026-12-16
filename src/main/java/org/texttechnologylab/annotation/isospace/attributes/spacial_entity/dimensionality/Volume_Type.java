
/* First created by JCasGen Mon Feb 10 20:12:00 CET 2020 */
package org.texttechnologylab.annotation.isospace.attributes.spacial_entity.dimensionality;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.cas.Type;
import org.texttechnologylab.annotation.isospace.attributes.spacial_entity.Dimensionality_Type;

/** 
 * Updated by JCasGen Thu Sep 03 10:00:15 CEST 2020
 * @generated */
public class Volume_Type extends Dimensionality_Type {
  /** @generated */
  @SuppressWarnings ("hiding")
  public final static int typeIndexID = Volume.typeIndexID;
  /** @generated 
     @modifiable */
  @SuppressWarnings ("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.isospace.attributes.spacial_entity.dimensionality.Volume");



  /** initialize variables to correspond with Cas Type and Features
	 * @generated
	 * @param jcas JCas
	 * @param casType Type 
	 */
  public Volume_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl)this.casType, getFSGenerator());

  }
}



    