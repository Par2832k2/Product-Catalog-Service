# ktor-product-catalog

This project was created using the [Ktor Project Generator](https://start.ktor.io).

## Description
Ktor application that serves as a simple product catalog API. 
It allows users to retrieve a list of products with discounts and taxation added based on their country.
And to apply discounts on certain products.

## Techs used
* Language - Kotlin
* Framework - Ktor
* Database - PostgreSQL
* ORM - Exposed

## Usage
* Build the application using `./gradlew build`
* Start the postgres database as a docker container for the application to connect to using the command below:
  ```bash
  docker compose up -d
  ```
* Run the main method in Application.kt






