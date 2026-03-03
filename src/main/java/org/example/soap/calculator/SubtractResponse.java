package org.example.soap.calculator;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
 "subtractResult"
})
@XmlRootElement(name = "SubtractResponse", namespace = "http://tempuri.org/")
public class SubtractResponse {

 @XmlElement(name = "SubtractResult", namespace = "http://tempuri.org/")
 protected int subtractResult;

 public int getSubtractResult() {
     return subtractResult;
 }

 public void setSubtractResult(int value) {
     this.subtractResult = value;
 }
}