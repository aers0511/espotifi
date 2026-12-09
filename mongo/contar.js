db.getCollectionNames().forEach(function(nombre) {
    print(nombre + ": " + db.getCollection(nombre).countDocuments({}));
});