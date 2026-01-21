package com.omrbranch.endpoints;

/**
 * =============================================================== Interface
 * Name : Endpoint Project : OMR Branch API Automation Framework
 *
 * Purpose: - Central place to maintain all API endpoint paths - Uses relative
 * URLs (baseURI handled by BaseClass)
 *
 * Author : Velmurugan
 * ===============================================================
 */
public interface Endpoint {
  String LOGIN_BASIC_AUTH = "/api/postmanBasicAuthLogin";
  String STATE_LIST = "/api/stateList";
  String CITY_LIST = "/api/cityList";
  String ADD_USER_ADDRESS = "/api/addUserAddress";
  String GET_USER_ADDRESS="/api/getUserAddress";
  String ADD_FAVOURITES = "/api/getUserFavourites";
  String MANAGE_USER_FAVOURITE = "/api/manageUserFavourite";
  String PRODUCT_LIST = "/api/productList";
  String CATEGORY_LIST ="/api/categoryList";
  String DELETE_ADDRESS = "/api/deleteAddress";
  String UPDATE_USER_ADDRESS="/api/updateUserAddress";  
  String CREATE_ORDER="/api/createOrder";
  String SET_ADDRESS= "/api/setAddress";
  String GET_CART_ITEMS= "/api/getCartItems";
  String ADD_TO_CART="/api/addToCart";
  String CLEAR_CART= "/api/clearCart";
  
  
}
