package com.tidiany.jfxmavendb.controller;

import com.tidiany.jfxmavendb.model.Product;
import com.tidiany.jfxmavendb.service.ProductService;
import com.tidiany.jfxmavendb.service.SessionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ProductListController implements Initializable {
    @FXML
    private TableView<Product> productTable;
    @FXML private TableColumn<Product, String> colName, colCategory;
    @FXML private TableColumn<Product, Double> colPrice;
    @FXML private TableColumn<Product, Integer> colStock;
    @FXML private TextField searchField;

    private final ProductService productService = new ProductService();
    private final ObservableList<Product> data = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        loadProducts();
    }

    private void loadProducts() {
//        try {
//            data.setAll(productService.findAll());
//            productTable.setItems(data);
//        } catch (SQLException e) {
//            showAlert("Erreur", "Impossible de charger les produits : " + e.getMessage());
//        }
    }

    @FXML private void handleSearch() {
//        try {
//            data.setAll(productService.search(searchField.getText()));
//        } catch (SQLException e) { e.printStackTrace(); }
    }

    @FXML private void handleNew() {
        openForm(null); // null = nouveau produit
    }

    @FXML private void handleLogout() {
        SessionManager.getInstance().logout();
        // rediriger vers login...
    }

    private void openForm(Product product) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tidiany/views/product-form.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            ProductFormController ctrl = loader.getController();
//            ctrl.setProduct(product);
//            ctrl.setOnSaved(this::loadProducts); // callback pour rafraîchir
            stage.showAndWait();
        } catch (IOException e) { e.printStackTrace(); }
    }
}
