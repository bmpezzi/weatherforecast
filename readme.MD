# Weather Forecast API

## Approach for Solving the Problem

To solve the problem, I created two APIs:
1. One for the current weather.
2. Another for additional weather information.

I also created two services:
1. One for coordinates.
2. Another for weather.

These services use their respective Feign clients. Additionally, I added two auxiliary utility classes to isolate the behavior from the services. The APIs return HTML instead of JSON for better visual representation.

## Choices Behind My Approach

- **FeignClient and Cacheable**: I used these because they are already embedded dependencies in Spring.
- **Groovy and Spock Framework**: I chose these for testing because I believe they are simpler and superior to JUnit, although I don't mind using JUnit.
- **Code Simplicity**: I aimed to make my classes and code as clean and simple as possible, adhering to the Single Responsibility Principle.

## Challenges and Complexities

The main challenge was that `Cacheable` does not provide a way to check if there was a cache hit or miss. To overcome this, I had to artificially check based on the amount of time the method took to execute.

## Extra Steps

If I had more time, I would:
- Look for another way to manage cache that could indicate whether the data came from the cache or not.
- Add more integration tests.

## I left both a postman collection and a file with both curls on /src/main/resources
