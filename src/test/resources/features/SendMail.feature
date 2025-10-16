Feature: Send an email using Gmail

  Background: 
    Given When launch "<browsername>" browser
   When Enter URL "https://www.google.co.in" in browser and maximize browser window
    And Wait for "<waittime>" seconds

  @Login
  Scenario Outline: Login to Gmail successfully
    When Enter email ID "<email>"
    And Click on Next button in email page
    And Enter password "<password>"
    And Click on Next button in password page
    Then Verify Gmail home page is displayed

    Examples: 
      | browsername | url                     | waittime | email                     | password |
      | chrome      | https://mail.google.com |       2000 | jhansi.jaanu191@gmail.com | yourpass |

  @Compose
  Scenario Outline: Compose and send a new email
    Given Verify Compose button is displayed and enabled
    When Click on Compose button
    And Enter To address "<toaddress>"
    And Enter Subject "<subject>"
    And Enter Message "<message>"
    And Click on Send button
    Then Verify email is sent successfully

    Examples: 
      | toaddress              | subject            | message                                   |
      | Kranthisai85@gmail.com | Automation Testing | This is a test email sent using Selenium. |

  @Logout
  Scenario Outline: Logout from Gmail
    When Click on Profile icon
    And Click on Sign out button
    Then Verify user is logged out successfully

    Examples: 
      | browsername | url                     | waittime |
      | chrome      | https://mail.google.com |       20 |
