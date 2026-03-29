package com.bookhive.model;

/**
 * Category - Model class representing a book category.
 */
public class Category {

    private int categoryId;
    private String categoryName;
    private String description;

    // ── Constructors ──────────────────────────────────────────

    public Category() {}

    public Category(String categoryName, String description) {
        this.categoryName = categoryName;
        this.description = description;
    }

    // ── Getters & Setters ─────────────────────────────────────

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Category{categoryId=" + categoryId + ", name='" + categoryName + "'}";
    }
}
