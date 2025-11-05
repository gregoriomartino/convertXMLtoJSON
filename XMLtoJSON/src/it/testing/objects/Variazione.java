package it.testing.objects;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;

import lombok.Data;

@XmlAccessorType(XmlAccessType.FIELD)
@Data
public class Variazione {
	private @XmlAttribute(name = "c_gal") String cGal;
	private @XmlElement(name = "TAG_LIST") TagList tagList;
}