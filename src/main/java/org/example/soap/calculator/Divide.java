package org.example.soap.calculator;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
 "intA",
 "intB"
})
@XmlRootElement(name = "Divide", namespace = "http://tempuri.org/")
public class Divide {

 @XmlElement(name = "intA", namespace = "http://tempuri.org/")
 protected int intA;

 @XmlElement(name = "intB", namespace = "http://tempuri.org/")
 protected int intB;

 public int getIntA() {
     return intA;
 }

 public void setIntA(int value) {
     this.intA = value;
 }

 public int getIntB() {
     return intB;
 }

 public void setIntB(int value) {
     this.intB = value;
 }
}