package com.ebac.tarefa;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.List;

public class ArquivoXML {
  public void gerarXML(List<Funcionario> funcionario, String caminho) {
    try {
      DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
      DocumentBuilder db = dbf.newDocumentBuilder();
      Document document = db.newDocument();

      Element root = document.createElement("Funcionários");
      document.appendChild(root);


      for (Funcionario func : funcionario) {
        Element elemento = document.createElement("Funcionário");
        root.appendChild(elemento);
        Element id = document.createElement("ID");
        elemento.appendChild(id);
        id.appendChild(document.createTextNode(func.getId()));

        Element nome = document.createElement("NOME");
        elemento.appendChild(nome);
        nome.appendChild(document.createTextNode(func.getNome()));

        Element cargo = document.createElement("CARGO");
        elemento.appendChild(cargo);
        cargo.appendChild(document.createTextNode(func.getCargo()));

        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        DOMSource source = new DOMSource(document);
        StreamResult gerar = new StreamResult(new File(caminho));
        transformer.transform(source, gerar);
      }

    } catch (ParserConfigurationException | TransformerException e) {
      throw new RuntimeException(e);
    }
  }
}
