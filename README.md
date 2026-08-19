# Kinjal Art - Test Automation Framework

This repository contains the test automation framework for the Kinjal Art web application. The framework uses Selenium WebDriver with Java and TestNG to automate various user flows and verify the functionality, UI, and responsiveness of the website.

## Detailed Test Specifications

The automation suite provides extensive test coverage with documented test IDs for traceability across the following domains:

### 1. Navigation & Routing (`NavigationTests.java`, `NavigationE2ETests.java`)
- **NAV_001 & NAV_002**: Click Kinjal's Art logo & Verify logo redirects to Home
- **NAV_003 & NAV_004**: Click All Artworks & Verify All Artworks page opens
- **NAV_005 & NAV_006**: Click Paintings & Verify Paintings page opens
- **NAV_007 & NAV_008**: Click Drawings & Verify Drawings page opens
- **NAV_009 & NAV_010**: Click Crafts & Verify Crafts page opens
- **NAV_011 & NAV_012**: Click Explore Collection & Verify Explore Collection opens correct page
- **NAV_013 & NAV_014**: Click Start Selling & Verify Start Selling page
- **NAV_015**: Verify all navigation links have valid href
- **NAV_016**: Verify navigation after browser refresh
- **NAV_017 & NAV_018**: Verify browser Back button & Forward button
- **End-to-End**: Navigate and Verify Artwork Details

### 2. Home Page (`HomePageTests.java`)
- **HOME_026**: Verify newsletter email field
- **HOME_027**: Verify Subscribe button
- **HOME_028**: Verify footer
- **HOME_029**: Verify Back to Top
*(Includes complete suite of HOME_001 to HOME_029 validating headers, hero sections, and featured artworks)*

### 3. Meet The Artist (`MeetTheArtistTests.java`)
- **MTA_001 to MTA_005**: Verify page loads, title, heading, artist name, and intro content
- **MTA_006 to MTA_008**: Verify 'My Artistic Journey' and 'My Specialties' sections
- **MTA_009 & MTA_010**: Verify 'My Creative Process' section and its 4 steps
- **MTA_011 to MTA_013**: Verify 'My Philosophy' and 'Why Choose My Artwork?' benefits
- **MTA_014 & MTA_015**: Verify 'Explore My Portfolio' and 'Contact Me' links
- **MTA_016 to MTA_020**: Verify footer links, social links (WhatsApp, Email), and copyright
- **MTA_021 to MTA_025**: Verify internal links, scrolling behavior, Back to Top, and browser compatibility
- **MTA_026 to MTA_030**: Verify responsive layout, no horizontal scrolling, image loading, and external links

### 4. Paintings & Artworks (`PaintingsTests.java`, `ArtworksTests.java`, `DrawingsTests.java`, `CraftsTests.java`)
- **PAINT_001 & PAINT_002**: Verify Paintings page loads and heading
- **PAINT_003 & PAINT_004**: Verify painting cards and images
- **PAINT_005 & PAINT_006**: Verify painting name and artist name
- **PAINT_007**: Verify painting price
- **PAINT_008**: Verify wishlist functionality on card
- **PAINT_009 & PAINT_010**: Click painting & Verify navigation to Product Details
- **PAINT_011**: Verify only painting products displayed (filtering)
- **PAINT_012**: Verify navigation back to Home
*(Similar test cases exist for Drawings, Crafts, and General Artworks)*

### 5. Product Details (`ProductDetailsTests.java`)
- **PROD_001 & PROD_011**: Verify Product Details page loads & URL validation
- **PROD_002**: Verify product name
- **PROD_003 & PROD_013**: Verify product image & zoom capability
- **PROD_004**: Verify product price
- **PROD_005**: Verify artist name
- **PROD_006**: Verify artwork category
- **PROD_007**: Verify artwork description
- **PROD_008**: Verify wishlist button
- **PROD_009**: Verify share functionality
- **PROD_010**: Verify contact artist functionality
- **PROD_012**: Verify back navigation
- **PROD_014 & PROD_015**: Verify missing product behavior & invalid URL handling

### 6. Newsletter Subscription (`NewsletterTests.java`)
- **NEWS_001**: Subscribe using uppercase email
- **NEWS_002**: Blank email validation
- **NEWS_003**: Invalid email format validation
- **NEWS_004**: Missing @ symbol validation
- **NEWS_005**: Missing domain validation
- **NEWS_006**: Missing username validation
- **NEWS_007**: Spaces in email validation
- **NEWS_008**: Special characters validation
- **NEWS_009**: Very long email validation
- **NEWS_010**: SQL injection string rejection
- **NEWS_011**: XSS string rejection
- **NEWS_012**: Leading/trailing spaces handling

### 7. Responsive Layout (`ResponsiveTests.java`)
- **RESP_001 to RESP_014**: Verify layout and components across multiple viewports and resolutions (mobile, tablet, desktop)
- **RESP_015**: Verify buttons accessible on mobile screens

### 8. Wishlist E2E (`WishlistE2ETests.java`)
- **End-to-End**: Add to Wishlist and Remove item successfully

### 9. Social Media Redirection (`SocialMediaTests.java`)
- **SOC_001**: Verify WhatsApp redirection and message configuration (verifies that clicking the WhatsApp link redirects to `wa.me`/`whatsapp.com` with the correct prefilled message parameters)
- **SOC_002**: Verify Instagram redirection and profile page (verifies redirection to correct artist profile page on Instagram)
- **SOC_003**: Verify Pinterest redirection and profile page (verifies redirection to correct artist profile/page on Pinterest)


## Tech Stack
- **Language**: Java
- **Automation Tool**: Selenium WebDriver
- **Testing Framework**: TestNG
- **Build Tool**: Maven

## Execution
To run the tests, you can execute the `testng.xml` suite or run the maven command:
```bash
mvn clean test
```
