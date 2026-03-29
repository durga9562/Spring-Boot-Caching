Here is Spring-Boot Caching Impementation ,we using few annoatations while implementing the Caching application.
1)@EnableCaching
2)@Cacheble
3)@CachePut
4)@CacheEvict

1) @EnableCaching:
This annotation is used to enable caching in the application. For that purpose, we use this annotation either in the main class or in a configuration class.

2) @Cacheable:
This annotation is used at the method level. For methods where data is frequently accessed, to reduce the burden on the database, we use this annotation. It stores the result in the cache and returns data from cache instead of hitting the DB for repeated requests.

3) @CachePut:
In a caching application, frequently accessed data is stored in the cache. If we update the data, there is a chance of getting old data from cache. To maintain data consistency, we use this annotation at the update method level. It always executes the method and updates the cache with the latest data, preventing data mismatch.

4) @CacheEvict:
This annotation is used for deletion or removing cache data. It is not same as @CachePut. When we delete data, we use this annotation to remove the corresponding data from cache as well, ensuring data consistency between cache and database.

@Cacheable → read + store
@CachePut → update cache
@CacheEvict → remove cache

