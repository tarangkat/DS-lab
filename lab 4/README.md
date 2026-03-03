# Lab 4: Data Scraping, Cleaning, and Preprocessing

## 1. Overview
The objective of this lab was to build a web scraper to collect book data from [Books to Scrape](https://books.toscrape.com), organize it into a structured dataset, and clean it for analysis.

## 2. Tools & Libraries Used
- **Requests**: To send HTTP requests and download the HTML content of the webpage.
- **BeautifulSoup (bs4)**: To parse the raw HTML and extract specific elements (tags) like titles, prices, and ratings.
- **Pandas**: To store the data in a DataFrame (table format) and perform data cleaning.

## 3. Step-by-Step Explanation

### A. Scraping Data (Extraction)
**Goal:** Extract raw information from the HTML.
- **Logic:** We identified that every book is contained within an `<article class="product_pod">` tag.
- **Extracted Fields:**
  - **Title:** Found in `<h3> <a>` tags.
  - **Price:** Found in `<p class="price_color">`.
  - **Rating:** Found in `<p class="star-rating">` (extracted as text like "Three").
  - **Availability:** Found in `<p class="instock availability">`.

### B. Creating the DataFrame
**Goal:** Organize the extracted data.
- We stored the scraped data into a list of lists.
- We converted this list into a **Pandas DataFrame** with columns: `Title`, `Price`, `Rating`, `Availability`.

### C. Data Cleaning (Preprocessing)
**Goal:** Convert "messy" text strings into usable numbers and booleans.

| Column | Original Format | Cleaned Format | Why? |
| :--- | :--- | :--- | :--- |
| **Price** | `£51.77` (String) | `51.77` (Float) | Removed currency symbol (`£`) to allow mathematical calculations (e.g., finding the average price). |
| **Rating** | `"Three"` (String) | `3` (Integer) | Mapped text words to numbers (`"One" -> 1`) for numerical analysis. |
| **Availability**| `"In stock"` (String) | `True` (Boolean) | Simplified text to `True` (Available) or `False` (Out of stock) for easier filtering. |

## 4. Final Outcome
- The final dataset has **20 rows** (one for each book on the first page).
- The data types are verified:
  - `Price` -> Float
  - `Rating` -> Integer
  - `Availability` -> Boolean
- The dataset is now ready for Exploratory Data Analysis (EDA).

## 5. Key Takeaway
This lab demonstrated the full pipeline of acquiring data: from **unstructured** web pages -> to **raw** lists -> to a **cleaned** and structured Pandas DataFrame.
