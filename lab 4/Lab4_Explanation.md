# Explanation of Lab 4: Web Scraping & Data Cleaning
**File Analyzed:** `U23CS148_lab4.ipynb`

## 1. Objective
The goal of this notebook is to scrape book data from **Books to Scrape** (a practice website), organize it into a structured dataset (DataFrame), and clean the data for analysis.

## 2. Code Breakdown

### A. Setup & Scraping
- **Library Info:** Used `requests` to get the page and `BeautifulSoup` to parse the HTML.
- **Target URL:** `https://books.toscrape.com/`
- **Extraction Strategy:**
  - Locate all book containers: `<article class="product_pod">`.
  - Loop through each container to find:
    - **Title:** From `<h3> <a>` tag.
    - **Price:** From `<p class="price_color">`.
    - **Rating:** From `<p class="star-rating">` (e.g., "Three").
    - **Availability:** From `<p class="instock availability">`.

### B. Data Structure
- Created a **Pandas DataFrame** with columns: `Title`, `Price`, `Rating`, `Availability`.
- **Initial State:** 20 rows (books from Page 1).
- **Quality Check:** `df.info()` showed columns were all strings/objects initially.

### C. Data Cleaning (Crucial Steps)
The raw data contained symbols and text that needed to be converted.

| Feature | Original Value | Cleaning Action in Code | Final Value |
| :--- | :--- | :--- | :--- |
| **Price** | `Â£51.77` | Removed `Â£` and whitespace using `.str.replace('Â£',' ').str.strip()` | `51.77` (Float) |
| **Rating** | `"Three"` | Mapped words to integers using a dictionary: `{"Three": 3, "One": 1...}` | `3` (Integer) |
| **Availability** | `"In stock"` | Checked string presence: `.str.contains("In stock")` | `True` (Boolean) |

*Note: The price symbol appeared as `Â£` in the notebook, likely due to an encoding mismatch (UTF-8 vs Latin-1). The code explicitly handles this by replacing `Â£`.*

### D. Analysis & Validation
- **Validation:** Checked for missing values (`df.isna().sum()`) -> **None found**.
- **Statistics:** `df.describe()` showed the average price is ~38.05 and average rating is 2.85.

## 3. Key Findings (Q&A Summary)
- **Pagination (Q3):** The site has a "Next" button (`li.next > a`) that links to `catalogue/page-N.html`. To scrape all books, instructions are to follow these links loop until no "Next" button exists.
- **Readiness (Q10):** The dataset is **not yet ready for modeling** because:
  1.  **Too Small:** Only 20 books (Page 1) were scraped.
  2.  **Missing Features:** Categories (e.g., "Travel", "Mystery") and UPC codes are missing.

## 4. Conclusion
This notebook successfully implements a **single-page scraper**. It identifies HTML tags correctly, extracts data, and performs necessary type conversions (String -> Number/Boolean). The next logical step would be to wrap the scraping logic in a loop to scrape all 1000 books across all 50 pages.
